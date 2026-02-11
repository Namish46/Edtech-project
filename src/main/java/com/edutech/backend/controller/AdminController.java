package com.edutech.backend.controller;

import com.edutech.backend.dto.AdminRequest;
import com.edutech.backend.model.entity.Admin;
import com.edutech.backend.repository.AdminRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private final AdminRepository adminRepository;

    public AdminController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    // Get all admins
    @GetMapping("/getAll")
    public ResponseEntity<List<Admin>> getAllAdmins() {
        return ResponseEntity.ok(adminRepository.findAll());
    }
    //Add new Admins
    @PostMapping("/add")
    public ResponseEntity<?> addAdmin(@RequestBody AdminRequest request) {
        System.out.println("Request received: " + request);
        if (request.getEmail() == null || request.getPassword() == null || request.getConfirmPassword() == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest().body("Passwords do not match");
        }
        if (adminRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        Admin admin = new Admin();
        admin.setEmail(request.getEmail());
        admin.setPassword(request.getPassword());
        admin.setCreatedAt(LocalDateTime.now());
        adminRepository.save(admin);
        return ResponseEntity.ok("Admin created successfully");
    }
    // Delete an admin by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAdmin(@PathVariable UUID id) {
        Optional<Admin> adminOpt = adminRepository.findById(id);
        if (adminOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Admin not found");
        }

        adminRepository.deleteById(id);
        return ResponseEntity.ok("Admin deleted successfully");
    }
}
