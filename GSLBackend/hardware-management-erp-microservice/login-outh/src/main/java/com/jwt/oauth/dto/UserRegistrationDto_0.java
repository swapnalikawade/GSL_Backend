package com.jwt.oauth.dto;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record UserRegistrationDto (
		@NotEmpty(message = "employee code must not be empty !")
		String employeeCode,
		
        @NotEmpty(message = "user name must not be empty !")
		String userName,
		
		@NotEmpty(message = "department code has been required !")
		String departmentCode,
		
		@NotEmpty(message = "user created by no must not be empty !")
        String userCreatedBy,
        
        String userCreatedDate,
        
        @NotEmpty(message = "user access must not be empty !")
        List<String> userAccess,
        
        @NotEmpty(message = "user role must not be empty !")
        String userRole,
        
        @NotEmpty(message = "user password must not be empty !")
        String userPassword,
        
        @NotEmpty(message = "user status must not be empty !")
        String userStatus
){ }
