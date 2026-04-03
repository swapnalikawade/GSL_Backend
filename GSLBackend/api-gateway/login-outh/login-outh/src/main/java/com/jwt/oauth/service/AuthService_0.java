package com.jwt.oauth.service;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.jwt.oauth.config.jwtAuth.JwtTokenGenerator;
import com.jwt.oauth.dto.AuthResponseDto;
import com.jwt.oauth.dto.UserInfoDto;
import com.jwt.oauth.dto.TokenType;
import com.jwt.oauth.dto.UserRegistrationDto;
import com.jwt.oauth.entity.RefreshTokenEntity;
import com.jwt.oauth.entity.UserInfoEntity;
import com.jwt.oauth.mapper.UserInfoMapper;
import com.jwt.oauth.repo.RefreshTokenRepo;
import com.jwt.oauth.repo.UserInfoRepo;
import com.jwt.oauth.repo.UserInfoRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author atquil
*/

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserInfoRepo userInfoRepo;
    private final UserInfoRepository userInfoRepository;
    private final JwtTokenGenerator jwtTokenGenerator;
    private final RefreshTokenRepo refreshTokenRepo;
    private final UserInfoMapper userInfoMapper;
    public AuthResponseDto getJwtTokensAfterAuthentication(Authentication authentication, HttpServletResponse response) {
        try
        {
            var userInfoEntity = userInfoRepo.findByEmployeeCode(authentication.getName())
                    .orElseThrow(()->{
                        log.error("[AuthService:userSignInAuth] User :{} not found",authentication.getName());
                        return new ResponseStatusException(HttpStatus.NOT_FOUND,"USER NOT FOUND ");});


            String accessToken = jwtTokenGenerator.generateAccessToken(authentication);
            String refreshToken = jwtTokenGenerator.generateRefreshToken(authentication);
            //Let's save the refreshToken as well
            saveUserRefreshToken(userInfoEntity,refreshToken);
            //Creating the cookie
            creatRefreshTokenCookie(response,refreshToken);
            log.info("[AuthService:userSignInAuth] Access token for user:{}, has been generated",userInfoEntity.getUserName());
            return  AuthResponseDto.builder()
                    .accessToken(accessToken)
                    .accessTokenExpiry(15 * 60)
                    .userName(userInfoEntity.getEmployeeCode())
                    .userRole(userInfoEntity.getUserRole())
                    .tokenType(TokenType.Bearer)
                    .build();


        }catch (Exception e){
            log.error("[AuthService:userSignInAuth]Exception while authenticating the user due to :"+e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"Please Try Again");
        }
    }

    private void saveUserRefreshToken(UserInfoEntity userInfoEntity, String refreshToken) {
        var refreshTokenEntity = RefreshTokenEntity.builder()
                .user(userInfoEntity)
                .refreshToken(refreshToken)
                .revoked(false)
                .build();
        refreshTokenRepo.save(refreshTokenEntity);
    }

    private Cookie creatRefreshTokenCookie(HttpServletResponse response, String refreshToken) {
        Cookie refreshTokenCookie = new Cookie("refresh_token",refreshToken);
        refreshTokenCookie.setHttpOnly(true);
        refreshTokenCookie.setSecure(true);
        refreshTokenCookie.setMaxAge(15 * 24 * 60 * 60 ); // in seconds
        response.addCookie(refreshTokenCookie);
        return refreshTokenCookie;
    }

    public Object getAccessTokenUsingRefreshToken(String authorizationHeader) {

        if(!authorizationHeader.startsWith(TokenType.Bearer.name())){
            return new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"Please verify your token type");
        }

        final String refreshToken = authorizationHeader.substring(7);

        //Find refreshToken from database and should not be revoked : Same thing can be done through filter.
        var refreshTokenEntity = refreshTokenRepo.findByRefreshToken(refreshToken)
                .filter(tokens-> !tokens.isRevoked())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"Refresh token revoked"));

        UserInfoEntity userInfoEntity = refreshTokenEntity.getUser();

        //Now create the Authentication object
        Authentication authentication =  createAuthenticationObject(userInfoEntity);

        //Use the authentication object to generate new accessToken as the Authentication object that we will have may not contain correct role.
        String accessToken = jwtTokenGenerator.generateAccessToken(authentication);

        return  AuthResponseDto.builder()
                .accessToken(accessToken)
                .accessTokenExpiry(5 * 60)
                .userName(userInfoEntity.getEmployeeCode())
                .userRole(userInfoEntity.getUserRole())
                .tokenType(TokenType.Bearer)
                .build();
    }

    private static Authentication createAuthenticationObject(UserInfoEntity userInfoEntity) {
        // Extract user details from UserDetailsEntity
        String username = userInfoEntity.getEmployeeCode();
        String password = userInfoEntity.getUserPassword();
        String roles = userInfoEntity.getUserRole();

        // Extract authorities from roles (comma-separated)
        String[] roleArray = roles.split(",");
        GrantedAuthority[] authorities = Arrays.stream(roleArray)
                .map(role -> (GrantedAuthority) role::trim)
                .toArray(GrantedAuthority[]::new);

        return new UsernamePasswordAuthenticationToken(username, password, Arrays.asList(authorities));
    }

    public AuthResponseDto registerUser(UserRegistrationDto userRegistrationDto,
                                        HttpServletResponse httpServletResponse) {
        try{
            log.info("[AuthService:registerUser]User Registration Started with :::{}",userRegistrationDto);

            Optional<UserInfoEntity> user = userInfoRepo.findByEmployeeCode(userRegistrationDto.employeeCode());
            if(user.isPresent()){
                throw new Exception("User Already Exist");
            }

            UserInfoEntity userDetailsEntity = userInfoMapper.convertToEntity(userRegistrationDto);
            Authentication authentication = createAuthenticationObject(userDetailsEntity);


            // Generate a JWT token
            String accessToken = jwtTokenGenerator.generateAccessToken(authentication);
            String refreshToken = jwtTokenGenerator.generateRefreshToken(authentication);

            UserInfoEntity savedUserDetails = userInfoRepo.save(userDetailsEntity);
            saveUserRefreshToken(userDetailsEntity,refreshToken);

            creatRefreshTokenCookie(httpServletResponse,refreshToken);

            log.info("[AuthService:registerUser] User:{} Successfully registered",savedUserDetails.getUserName());
            return   AuthResponseDto.builder()
                    .accessToken(accessToken)
                    .accessTokenExpiry(5 * 60)
                    .userName(savedUserDetails.getEmployeeCode())
                    .userRole(savedUserDetails.getUserRole())
                    .tokenType(TokenType.Bearer)
                    .build();


        }catch (Exception e){
            log.error("[AuthService:registerUser]Exception while registering the user due to :"+e.getMessage());
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,e.getMessage());
        }
    }
    
    public List<UserInfoEntity> getAllUser(){
    	return userInfoRepo.findAll();
    }
    
    public UserInfoDto getUserByEmployeeCode(String employeeCode) {
        return userInfoRepository.findByEmployeeCode(employeeCode)
                .map(this::convertToDto)
                .orElse(null);  // or throw a custom exception
    }
    
    public List<UserInfoDto> getAllUserInfo() {
        List<UserInfoEntity> entities = userInfoRepository.findAll();
        return entities.stream()
                       .map(this::convertToDto)
                       .collect(Collectors.toList());
    }

    public UserInfoDto updateUser(String employeeCode, UserRegistrationDto dto) {

        UserInfoEntity existingUser = userInfoRepo.findByEmployeeCode(employeeCode)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔥 UPDATE FIELDS
        existingUser.setUserName(dto.userName());
        existingUser.setDepartmentCode(dto.departmentCode());
        existingUser.setUserCreatedBy(dto.userCreatedBy());
        existingUser.setUserCreatedDate(dto.userCreatedDate());
        existingUser.setUserAccess(dto.userAccess());
        existingUser.setUserRole(dto.userRole());
        existingUser.setUserPassword(dto.userPassword());
        existingUser.setUserStatus(dto.userStatus());

        // 👉 NEW FIELD
        existingUser.setAlternativeUser(dto.alternativeUser());

        UserInfoEntity saved = userInfoRepo.save(existingUser);

        return convertToDto(saved);
    }
    
    
    public UserInfoDto updateUserStatus(Long userId, UserInfoDto dto) {

        UserInfoEntity user = userInfoRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔥 STATUS UPDATE
        user.setUserStatus(dto.getUserStatus());

        // 🔥 LOCK / UNLOCK LOGIC
        if ("Locked".equals(dto.getUserStatus())) {
            user.setUserLockingReason(dto.getUserLockingReason());
        } else {
            user.setUserUnlockingReason(dto.getUserUnlockingReason());
        }

        user.setUserLockingUpdatedDate(dto.getUserLockingUpdatedDate());

        UserInfoEntity saved = userInfoRepo.save(user);

        return convertToDto(saved);
    }
    private UserInfoDto convertToDto(UserInfoEntity entity) {
        return new UserInfoDto(
                entity.getUserId(),
                entity.getEmployeeCode(),
                entity.getUserName(),
                entity.getDepartmentCode(),
                entity.getUserCreatedBy(),
                entity.getUserCreatedDate(),
                entity.getUserAccess(),
                entity.getUserRole(),
                entity.getUserPassword(),
                entity.getUserStatus(),
                entity.getAlternativeUser(),
                entity.getUserAvailable(),

                // 🔥 ADD THESE (MISSING)
                entity.getUserLockingReason(),
                entity.getUserUnlockingReason(),
                entity.getUserLockingUpdatedDate()
        );
    }
}
