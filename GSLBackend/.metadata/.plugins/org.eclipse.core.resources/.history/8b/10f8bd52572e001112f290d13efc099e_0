package com.jwt.oauth.dto;

import java.util.List;
import jakarta.validation.constraints.NotEmpty;

public record UserRegistrationDto (

        @NotEmpty(message = "employee code must not be empty !")
        String employeeCode,
        
        @NotEmpty(message = "user name must not be empty !")
        String userName,
        
        // optional ठेवले (already correct 👍)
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
        String userStatus, 
        
        String alternativeUser,

        // ✅ NEW FIELD ADDED
        String reason   // 🔥 NO validation (important)

){ }