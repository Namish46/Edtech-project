package com.edutech.backend.dto;

import lombok.Data;

@Data
public class AdminRequest {
    private String email;
    private String password;
    private String confirmPassword;
}
