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
import com.jwt.oauth.dto.ChangePasswordDto;
import com.jwt.oauth.dto.UserInfoDto;
import com.jwt.oauth.dto.TokenType;
import com.jwt.oauth.dto.UserRegistrationDto;
import com.jwt.oauth.entity.RefreshTokenEntity;
import com.jwt.oauth.entity.UserInfoEntity;
import com.jwt.oauth.mapper.UserInfoMapper;
import com.jwt.oauth.repo.RefreshTokenRepo;
import com.jwt.oauth.repo.UserInfoRepo;
import com.jwt.oauth.repo.UserInfoRepository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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

    // ================= LOGIN =================
    public AuthResponseDto getJwtTokensAfterAuthentication(Authentication authentication, HttpServletResponse response) {

        var user = userInfoRepo.findByEmployeeCode(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "USER NOT FOUND"));

        // 🔥 BLOCK LOGIN IF LOCKED
        if ("Inactive".equalsIgnoreCase(user.getUserStatus())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                    "User Locked: " + user.getReason());
        }

        String accessToken = jwtTokenGenerator.generateAccessToken(authentication);
        String refreshToken = jwtTokenGenerator.generateRefreshToken(authentication);

        saveUserRefreshToken(user, refreshToken);
        createCookie(response, refreshToken);

        return AuthResponseDto.builder()
                .accessToken(accessToken)
                .accessTokenExpiry(15 * 60)
                .userName(user.getEmployeeCode())
                .userRole(user.getUserRole())
                .tokenType(TokenType.Bearer)
                .build();
    }
    public Object getAccessTokenUsingRefreshToken(String authorizationHeader) {

        if (!authorizationHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid Token");
        }

        String refreshToken = authorizationHeader.substring(7);

        var token = refreshTokenRepo.findByRefreshToken(refreshToken)
                .filter(t -> !t.isRevoked())
                .orElseThrow(() -> new RuntimeException("Refresh token expired"));

        UserInfoEntity user = token.getUser();

        // 🔥 BLOCK LOGIN IF LOCKED
        if ("Inactive".equalsIgnoreCase(user.getUserStatus())){
            throw new RuntimeException("User Locked: " + user.getReason());
        }

        Authentication auth = createAuthenticationObject(user);

        String accessToken = jwtTokenGenerator.generateAccessToken(auth);

        return AuthResponseDto.builder()
                .accessToken(accessToken)
                .accessTokenExpiry(5 * 60)
                .userName(user.getEmployeeCode())
                .userRole(user.getUserRole())
                .tokenType(TokenType.Bearer)
                .build();
    }
    // ================= REGISTER =================
    public AuthResponseDto registerUser(UserRegistrationDto dto, HttpServletResponse response) {

        if (userInfoRepo.findByEmployeeCode(dto.employeeCode()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User Already Exists");
        }

        UserInfoEntity user = userInfoMapper.convertToEntity(dto);

        // ✅ DEFAULT STATUS
        user.setUserStatus("Active");

        // ✅ reason optional
        user.setReason(dto.reason() != null ? dto.reason() : null);

        Authentication auth = createAuthenticationObject(user);

        String accessToken = jwtTokenGenerator.generateAccessToken(auth);
        String refreshToken = jwtTokenGenerator.generateRefreshToken(auth);

        userInfoRepo.save(user);
        saveUserRefreshToken(user, refreshToken);
        createCookie(response, refreshToken);

        return AuthResponseDto.builder()
                .accessToken(accessToken)
                .accessTokenExpiry(5 * 60)
                .userName(user.getEmployeeCode())
                .userRole(user.getUserRole())
                .tokenType(TokenType.Bearer)
                .build();
    }

    // ================= LOCK =================
    public String lockUser(String employeeCode, String reason) {

        UserInfoEntity user = userInfoRepo.findByEmployeeCode(employeeCode)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUserStatus("Inactive"); // 🔒 LOCK
        user.setReason(reason);

        userInfoRepo.save(user);

        return "User Locked";
    }
    // ================= UNLOCK =================
    public String unlockUser(String employeeCode) {

        UserInfoEntity user = userInfoRepo.findByEmployeeCode(employeeCode)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUserStatus("Active"); // 🔓 UNLOCK

        // OPTIONAL
        // user.setReason(null);

        userInfoRepo.save(user);

        return "User Unlocked";
    }
    // ================= UPDATE =================
    public UserInfoDto updateUser(String empCode, UserRegistrationDto dto) {

       
        UserInfoEntity user = userInfoRepo.findByEmployeeCode(empCode)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUserName(dto.userName());
        user.setDepartmentCode(dto.departmentCode());
        user.setUserRole(dto.userRole());
        user.setUserAccess(dto.userAccess());
        user.setAlternativeUser(dto.alternativeUser());

        // optional reason
        if (dto.reason() != null) {
            user.setReason(dto.reason());
        }

        userInfoRepo.save(user);

        return convertToDto(user);
    }

    // ================= GET =================
    public List<UserInfoDto> getAllUserInfo() {
       // return userInfoRepository.findAll()
        		return userInfoRepo.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public UserInfoDto getUserByEmployeeCode(String empCode) {
        return userInfoRepository.findByEmployeeCode(empCode)
                .map(this::convertToDto)
                .orElse(null);
    }

    // ================= DTO =================
   public UserInfoDto convertToDto(UserInfoEntity u) {
        return new UserInfoDto(
                u.getUserId(),
                u.getEmployeeCode(),
                u.getUserName(),
                u.getDepartmentCode(),
                u.getUserCreatedBy(),
                u.getUserCreatedDate(),

                u.getUserAccess() != null ? u.getUserAccess() : new ArrayList<>(),

                u.getUserRole(),

                null, // 🔥 NEVER SEND PASSWORD

                u.getUserStatus(),
                u.getAlternativeUser(),
                u.getReason()
        );
    }

    // ================= HELPER =================
    private void saveUserRefreshToken(UserInfoEntity user, String token) {
        refreshTokenRepo.save(RefreshTokenEntity.builder()
                .user(user)
                .refreshToken(token)
                .revoked(false)
                .build());
    }

    private void createCookie(HttpServletResponse res, String token) {
        Cookie cookie = new Cookie("refresh_token", token);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setMaxAge(15 * 24 * 60 * 60);
        res.addCookie(cookie);
    }

    private static Authentication createAuthenticationObject(UserInfoEntity user) {
        String[] roles = user.getUserRole().split(",");
        GrantedAuthority[] auth = Arrays.stream(roles)
                .map(r -> (GrantedAuthority) r::trim)
                .toArray(GrantedAuthority[]::new);

        return new UsernamePasswordAuthenticationToken(
                user.getEmployeeCode(),
                user.getUserPassword(),
                Arrays.asList(auth)
        );
    }
    public void deleteUser(String prefix, String year, String code, String deletedBy) {

        String empCode = prefix + "/" + year + "/" + code;

        UserInfoEntity user = userInfoRepo.findByEmployeeCode(empCode)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ validation
        if (deletedBy == null || deletedBy.isBlank()) {
            throw new RuntimeException("Invalid deletedBy");
        }

        userInfoRepo.delete(user);
    }
    
    
    public void deleteMultipleUsers(List<String> employeeCodes, String deletedBy) {
        for (String empCode : employeeCodes) {
            String[] parts = empCode.split("/");
            deleteUser(parts[0], parts[1], parts[2], deletedBy);
        }
    }
    public String changePassword(ChangePasswordDto dto) {

        UserInfoEntity user = userInfoRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔥 password update
        user.setUserPassword(dto.getNewPassword());

        userInfoRepository.save(user);

        return "Password changed successfully";
    }
}