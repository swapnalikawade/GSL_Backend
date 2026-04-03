package com.jwt.oauth.controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwt.oauth.dto.UserInfoDto;
import com.jwt.oauth.dto.UserRegistrationDto;
import com.jwt.oauth.entity.UserInfoEntity;
import com.jwt.oauth.service.AuthService;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * @author atquil
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;
//    @PostMapping("/sign-in")
//    public ResponseEntity<?> authenticateUser(Authentication authentication,HttpServletResponse response){
//
//        return ResponseEntity.ok(authService.getJwtTokensAfterAuthentication(authentication,response));
//    }
    @PostMapping("/sign-in")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request,
                                   HttpServletResponse response) {

        String username = request.get("username");
        String password = request.get("password");

        Authentication authentication =
            new UsernamePasswordAuthenticationToken(username, password);

        return ResponseEntity.ok(
            authService.getJwtTokensAfterAuthentication(authentication, response)
        );
    }

    @PreAuthorize("hasAuthority('SCOPE_REFRESH_TOKEN')")
    @PostMapping ("/refresh-token")
    public ResponseEntity<?> getAccessToken(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader){
        return ResponseEntity.ok(authService.getAccessTokenUsingRefreshToken(authorizationHeader));
    }

    @PostMapping("/sign-up")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationDto userRegistrationDto,
                                          BindingResult bindingResult, HttpServletResponse httpServletResponse){

        log.info("[AuthController:registerUser]Signup Process Started for user:{}",userRegistrationDto.userName());
        if (bindingResult.hasErrors()) {
            List<String> errorMessage = bindingResult.getAllErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

            System.out.println("VALIDATION ERROR: " + errorMessage); // 🔥 ADD THIS

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
        }
        return ResponseEntity.ok(authService.registerUser(userRegistrationDto,httpServletResponse));
    }
    
    @GetMapping("/fetch-all-user")
    public ResponseEntity<List<UserInfoDto>> getAllUsersInfo(){
    	try {
    		List<UserInfoDto> list = authService.getAllUserInfo();
    		return new ResponseEntity<List<UserInfoDto>>(list,HttpStatus.OK);
    	}
    	catch(NoSuchElementException e) {
    		return new ResponseEntity<List<UserInfoDto>>(HttpStatus.NOT_FOUND);
    	}
    }
    @PutMapping("/update-user/{prefix}/{year}/{code}")
    public ResponseEntity<?> updateUser(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @Valid @RequestBody UserRegistrationDto dto) {
        try {
            String employeeCode = prefix + "/" + year + "/" + code;

            UserInfoDto updatedUser = authService.updateUser(employeeCode, dto);

            return ResponseEntity.ok(updatedUser);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    
    @GetMapping("/username/{employeeCode}")
    public ResponseEntity<UserInfoDto> getUserByEmployeeCode(@PathVariable(name ="employeeCode") String employeeCode) {
        UserInfoDto user = authService.getUserByEmployeeCode(employeeCode);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }
    @PutMapping("/update-user-status/{id}")
    public ResponseEntity<?> updateUserStatus(
            @PathVariable Long id,
            @RequestBody UserInfoDto dto) {

        try {
            UserInfoDto updatedUser = authService.updateUserStatus(id, dto);
            return ResponseEntity.ok(updatedUser);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}