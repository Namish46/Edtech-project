package com.edutech.backend.controller;

import com.edutech.backend.model.entity.Admin;
import com.edutech.backend.repository.AdminRepository;

import com.edutech.backend.service.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private JWTService jwtService;

    // ADMIN LOGIN API
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String password = request.get("password");

        Optional<Admin> adminOpt = adminRepository.findByEmail(email);
        if (adminOpt.isPresent() &&
                adminOpt.get().getPassword().equals(password)) {

            String token = jwtService.generateToken(email);
            return Map.of("token", token);

        } else {
            throw new RuntimeException("Invalid email or password");
        }
    }
}
