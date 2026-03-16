package com.example.finance.repository;

import com.example.finance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // For login
    Optional<User> findByEmail(String email);

    // For DataInitializer & validation
    boolean existsByEmail(String email);
}
