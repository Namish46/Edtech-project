package com.edutech.backend.dto;

import lombok.Data;

@Data
public class StudentRequest {
    private String fullName;
    private String email;
    private String password;
    private String confirmPassword;
    private String schoolClass;
    private String schoolName;
}
