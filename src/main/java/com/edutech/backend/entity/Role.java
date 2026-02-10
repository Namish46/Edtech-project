package com.edutech.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class Role {
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

}
