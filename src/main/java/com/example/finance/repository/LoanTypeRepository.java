package com.example.finance.repository;

import com.example.finance.model.LoanTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoanTypeRepository extends JpaRepository<LoanTypeEntity, Long> {
    Optional<LoanTypeEntity> findByName(String name);
}