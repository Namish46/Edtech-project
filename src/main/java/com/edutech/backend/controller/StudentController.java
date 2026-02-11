package com.edutech.backend.controller;

import com.edutech.backend.dto.StudentRequest;
import com.edutech.backend.model.entity.Student;
import com.edutech.backend.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository studentRepository;
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Create new student
    @PostMapping("/create")
    public ResponseEntity<?> createStudent(@RequestBody StudentRequest request) {

        // Validate required fields
        if (request.getFullName() == null || request.getEmail() == null || request.getPassword() == null || request.getConfirmPassword() == null || request.getSchoolClass() == null || request.getSchoolName() == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest().body("Passwords do not match");
        }

        if (studentRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        Student student = new Student();
        student.setFullName(request.getFullName());
        student.setEmail(request.getEmail());
        student.setPassword(request.getPassword()); // hash later if needed
        student.setSchoolClass(request.getSchoolClass());
        student.setSchoolName(request.getSchoolName());
        student.setCreatedAt(LocalDateTime.now());
        studentRepository.save(student);
        return ResponseEntity.ok("Student created successfully");
    }

    // Search students by name implemented
    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String name) {
        return studentRepository.findByFullNameContainingIgnoreCase(name);
    }

    // Delete student by ID using request parameter
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam UUID id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.ok("Student deleted successfully");
        } else {
            return ResponseEntity.status(404).body("Student not found");
        }
    }




}
