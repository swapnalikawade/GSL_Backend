package com.jwt.oauth.mapper;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.jwt.oauth.dto.UserRegistrationDto;
import com.jwt.oauth.entity.UserInfoEntity;
@Component
@RequiredArgsConstructor
public class UserInfoMapper {

    private final PasswordEncoder passwordEncoder;

    public UserInfoEntity convertToEntity(UserRegistrationDto dto) {

        UserInfoEntity entity = new UserInfoEntity();

        entity.setEmployeeCode(dto.employeeCode());
        entity.setUserName(dto.userName());
        entity.setDepartmentCode(dto.departmentCode());
        entity.setUserCreatedBy(dto.userCreatedBy());
//        entity.setUserCreatedDate(dto.userCreatedDate());
        entity.setUserAccess(
        	    dto.userAccess() != null ? dto.userAccess() : List.of()
        	);
        entity.setUserRole(dto.userRole());

        // 🔥 ENCODE PASSWORD
        entity.setUserPassword(passwordEncoder.encode(dto.userPassword()));

        entity.setUserStatus(
        	    dto.userStatus() != null ? dto.userStatus() : "Active"
        	);

        // 🔥 ADD THIS (VERY IMPORTANT)
        entity.setAlternativeUser(
            dto.alternativeUser() != null ? dto.alternativeUser() : dto.employeeCode()
        );

        // 🔥 ADD THIS (VERY IMPORTANT)
        entity.setUserAvailable(true);

        return entity;
    }
}