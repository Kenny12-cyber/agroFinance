package com.example.finance.controller;

import com.example.finance.model.Insurance;
import com.example.finance.repository.InsuranceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/insurances")
public class AdminInsuranceController {

    @Autowired
    private InsuranceRepository insuranceRepo;

    // 1️⃣ View all pending insurance applications
    @GetMapping("/pending")
    public List<Insurance> getPendingInsurances() {
        return insuranceRepo.findByStatus("PENDING");
    }

    // 2️⃣ Approve insurance
    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approveInsurance(@PathVariable Long id) {

        Insurance insurance = insuranceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Insurance not found"));

        insurance.setStatus("APPROVED");
        insuranceRepo.save(insurance);

        return ResponseEntity.ok("Insurance approved successfully");
    }

    // 3️⃣ Reject insurance
    @PutMapping("/{id}/reject")
    public ResponseEntity<?> rejectInsurance(@PathVariable Long id) {

        Insurance insurance = insuranceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Insurance not found"));

        insurance.setStatus("REJECTED");
        insuranceRepo.save(insurance);

        return ResponseEntity.ok("Insurance rejected");
    }
}
