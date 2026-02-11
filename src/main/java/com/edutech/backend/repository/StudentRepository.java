package com.edutech.backend.repository;

import com.edutech.backend.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {
    boolean existsByEmail(String email);
    List<Student> findByFullNameContainingIgnoreCase(String name);
    Optional<Student> findByEmail(String email);
}
