package com.jwt.oauth.controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.jwt.oauth.dto.ChangePasswordDto;
import com.jwt.oauth.dto.UserInfoDto;
import com.jwt.oauth.dto.UserRegistrationDto;
import com.jwt.oauth.service.AuthService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/users")
public class AuthController {

    private final AuthService authService;

    // 🔐 LOGIN
    @PostMapping("/sign-in")
    public ResponseEntity<?> authenticateUser(Authentication authentication,
                                              HttpServletResponse response) {
        return ResponseEntity.ok(
                authService.getJwtTokensAfterAuthentication(authentication, response)
        );
    }

    // 🔄 REFRESH TOKEN
    @PreAuthorize("hasAuthority('SCOPE_REFRESH_TOKEN')")
    @PostMapping("/refresh-token")
    public ResponseEntity<?> getAccessToken(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String header) {
        return ResponseEntity.ok(authService.getAccessTokenUsingRefreshToken(header));
    }

    // 🆕 REGISTER
    @PostMapping("/sign-up")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationDto dto,
                                          BindingResult bindingResult,
                                          HttpServletResponse response) {

        if (bindingResult.hasErrors()) {
            List<String> errors = bindingResult.getAllErrors()
                    .stream()
                    .map(DefaultMessageSourceResolvable::getDefaultMessage)
                    .toList();

            return ResponseEntity.badRequest().body(errors);
        }

        return ResponseEntity.ok(authService.registerUser(dto, response));
    }

    // 📄 GET ALL USERS
    @GetMapping("/all")
    public ResponseEntity<List<UserInfoDto>> getAllUsers() {
        return ResponseEntity.ok(authService.getAllUserInfo());
    }

    // 🔍 GET USER BY EMP CODE
    @GetMapping("/{employeeCode}")
    public ResponseEntity<UserInfoDto> getUser(@PathVariable String employeeCode) {
        UserInfoDto user = authService.getUserByEmployeeCode(employeeCode);
        return user != null
                ? ResponseEntity.ok(user)
                : ResponseEntity.notFound().build();
    }

   
    @PutMapping("/update/{prefix}/{year}/{code}")
    public ResponseEntity<UserInfoDto> updateUser(@PathVariable String prefix,
                                                 @PathVariable String year,
                                                 @PathVariable String code,
                                                 @RequestBody UserRegistrationDto dto) {
    	String employeeId = prefix + "/" + year + "/" + code;

        return ResponseEntity.ok(
                authService.updateUser(employeeId, dto)
        );
    }
   
    @PutMapping("/lock/{employeeCode}")
    public ResponseEntity<?> lockUser(@PathVariable String employeeCode,
                                      @RequestBody String reason) {

        return ResponseEntity.ok(
                authService.lockUser(employeeCode, reason)
        );
    }

    @PutMapping("/unlock/{employeeCode}")
    public ResponseEntity<?> unlockUser(@PathVariable String employeeCode) {

        return ResponseEntity.ok(
                authService.unlockUser(employeeCode)
        );
    }

    // ❌ DELETE USER
    @DeleteMapping("/delete/{prefix}/{year}/{code}/{deletedBy}")
    public ResponseEntity<?> deleteUser(@PathVariable String prefix,
                                        @PathVariable String year,
                                        @PathVariable String code,
                                        @PathVariable String deletedBy) {

        authService.deleteUser(prefix, year, code, deletedBy);
        return ResponseEntity.ok("User deleted successfully");
    }
    @PostMapping("/delete-multiple")
    public ResponseEntity<?> deleteMultiple(@RequestBody List<String> employeeCodes,
                                            @RequestParam String deletedBy) {

        authService.deleteMultipleUsers(employeeCodes, deletedBy);
        return ResponseEntity.ok("Users deleted successfully");
    }
@PostMapping("/change-password")
public ResponseEntity<?> changePassword(@RequestBody ChangePasswordDto dto) {
    return ResponseEntity.ok(authService.changePassword(dto));
}
}