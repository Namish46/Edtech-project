package com.edutech.backend.repository;

import com.edutech.backend.model.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AdminRepository extends JpaRepository<Admin, UUID> {

    boolean existsByEmail(String email); // already added for add admin

    Optional<Admin> findByEmail(String email); // add this for login
}
