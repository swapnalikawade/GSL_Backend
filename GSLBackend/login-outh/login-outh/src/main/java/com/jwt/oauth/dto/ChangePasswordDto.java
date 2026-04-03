package com.jwt.oauth.dto;

import lombok.Data;

@Data
public class ChangePasswordDto {
    private Long userId;
    private String newPassword;
}