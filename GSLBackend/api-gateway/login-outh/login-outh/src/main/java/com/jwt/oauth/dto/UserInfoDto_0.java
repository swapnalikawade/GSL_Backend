package com.jwt.oauth.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoDto {

    private Long userId;

    private String employeeCode;
    private String userName;
    private String departmentCode;

    private String userCreatedBy;
    private String userCreatedDate;

    private List<String> userAccess;
    private String userRole;
    private String userPassword;

    private String userStatus;

    private String alternativeUser;

    // 🔥 NEW FIELD ADDED
    private Boolean userAvailable;
    // 🔥 ADD THESE
    private String userLockingReason;
    private String userUnlockingReason;
    private String userLockingUpdatedDate;
}