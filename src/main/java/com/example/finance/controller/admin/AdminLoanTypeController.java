package com.example.finance.controller.admin;

import com.example.finance.model.LoanTypeEntity;
import com.example.finance.repository.LoanTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/loan-types")
public class AdminLoanTypeController {

    @Autowired
    private LoanTypeRepository repo;

    // 🔹 View all loan types
    @GetMapping
    public List<LoanTypeEntity> getAll() {
        return repo.findAll();
    }

    // 🔹 Add new loan type
    @PostMapping
    public ResponseEntity<?> create(@RequestBody LoanTypeEntity loanType) {
        repo.save(loanType);
        return ResponseEntity.ok("Loan type created");
    }

    // 🔹 Delete loan type
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok("Loan type deleted");
    }
}