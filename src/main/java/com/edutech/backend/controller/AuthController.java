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

    //Login Route
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");

        Optional<Admin> adminOption = adminRepository.findByEmail(email);
        if (adminOption.isPresent() && adminOption.get().getPassword().equals(password)) {
            String token = jwtService.generateToken(email);
            return Map.of("token", token);
        } else {
            throw new RuntimeException("Invalid email or password");
        }
    }
    //Signup Only done via postman
    @PostMapping("/signup")
    public Admin signup(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");

        Optional<Admin> existing = adminRepository.findByEmail(email);
        if (existing.isPresent()) {
            throw new RuntimeException("Admin with this email already exists");
        }
        Admin admin = new Admin();
        admin.setEmail(email);
        admin.setPassword(password);
        return adminRepository.save(admin);
    }
}
