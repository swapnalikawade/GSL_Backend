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

   
        public UserInfoEntity convertToEntity(UserRegistrationDto dto) {

            UserInfoEntity user = new UserInfoEntity();

            user.setEmployeeCode(dto.employeeCode());
            user.setUserName(dto.userName());
            user.setDepartmentCode(dto.departmentCode());

            user.setUserCreatedBy(dto.userCreatedBy());
            user.setUserCreatedDate(
                    dto.userCreatedDate() != null ? dto.userCreatedDate() : java.time.LocalDate.now().toString()
            );

            user.setUserAccess(dto.userAccess());
            user.setUserRole(dto.userRole());

            // 🔐 SAFE password encode
            if (dto.userPassword() != null) {
                user.setUserPassword(passwordEncoder.encode(dto.userPassword()));
            }

            user.setUserStatus(dto.userStatus() != null ? dto.userStatus() : "Active");

            user.setAlternativeUser(dto.alternativeUser());

          user.setReason(dto.reason() != null ? dto.reason() : null);

            return user;
        }
    }