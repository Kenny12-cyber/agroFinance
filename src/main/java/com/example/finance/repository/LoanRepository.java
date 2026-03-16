package com.example.finance.repository;

import com.example.finance.model.Loan;
import com.example.finance.model.LoanStatus;
import com.example.finance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    // 🔍 Get all loans by a specific farmer
    List<Loan> findByFarmer(User farmer);

    // 🔍 Get all loans by status (optional – for admin later)
    List<Loan> findByStatus(LoanStatus status);
}
