package com.example.finance.controller;

import com.example.finance.model.Loan;
import com.example.finance.model.LoanStatus;
import com.example.finance.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/loans")
public class AdminLoanController {

    @Autowired
    private LoanRepository loanRepo;

    // 🔹 View all loan applications
    @GetMapping
    public List<Loan> getAllLoans() {
        return loanRepo.findAll();
    }

    // 🔹 View pending loans only
    @GetMapping("/pending")
    public List<Loan> getPendingLoans() {
        return loanRepo.findByStatus(LoanStatus.PENDING);
    }

    // 🔹 Approve loan
    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approveLoan(@PathVariable Long id) {

        Loan loan = loanRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setStatus(LoanStatus.APPROVED); // ✅ FIX
        loanRepo.save(loan);

        return ResponseEntity.ok("Loan approved successfully");
    }

    // 🔹 Reject loan
    @PutMapping("/{id}/reject")
    public ResponseEntity<?> rejectLoan(@PathVariable Long id) {

        Loan loan = loanRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setStatus(LoanStatus.REJECTED); // ✅ FIX
        loanRepo.save(loan);

        return ResponseEntity.ok("Loan rejected successfully");
    }
}