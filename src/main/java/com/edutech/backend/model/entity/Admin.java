package com.edutech.backend.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

    @Entity
    @Table(name="admins")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor

    public class Admin {
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        @Column(columnDefinition = "uuid")
        private UUID id;

        @Column (unique = true, nullable=false)
        private String email;

        @Column (nullable = false)
        private String password;

        @Column(nullable = false)
        private LocalDateTime created_at=LocalDateTime.now();
    }
    