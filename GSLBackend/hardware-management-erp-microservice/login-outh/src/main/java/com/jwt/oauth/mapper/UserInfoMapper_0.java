package com.jwt.oauth.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.jwt.oauth.dto.UserRegistrationDto;
import com.jwt.oauth.entity.UserInfoEntity;

@Component
@RequiredArgsConstructor
public class UserInfoMapper {

    private final PasswordEncoder passwordEncoder;
    public UserInfoEntity convertToEntity(UserRegistrationDto userRegistrationDto) {
        UserInfoEntity userInfoEntity = new UserInfoEntity();
        userInfoEntity.setEmployeeCode(userRegistrationDto.employeeCode());
        userInfoEntity.setUserName(userRegistrationDto.userName());
        userInfoEntity.setDepartmentCode(userRegistrationDto.departmentCode());
        userInfoEntity.setUserCreatedBy(userRegistrationDto.userCreatedBy());
        userInfoEntity.setUserCreatedDate(userRegistrationDto.userCreatedDate());
        userInfoEntity.setUserAccess(userRegistrationDto.userAccess());
        userInfoEntity.setUserRole(userRegistrationDto.userRole());
        userInfoEntity.setUserPassword(passwordEncoder.encode(userRegistrationDto.userPassword()));
        userInfoEntity.setUserStatus(userRegistrationDto.userStatus());
        return userInfoEntity;
    }
}

