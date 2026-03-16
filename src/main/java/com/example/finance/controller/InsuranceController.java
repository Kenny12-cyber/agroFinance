package com.example.finance.controller;

import com.example.finance.dto.InsuranceRequest;
import com.example.finance.model.Insurance;
import com.example.finance.repository.InsuranceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/insurance")
public class InsuranceController {

    @Autowired
    private InsuranceRepository insuranceRepo;

    // ✅ Apply for insurance
    @PostMapping("/apply")
    public ResponseEntity<?> applyInsurance(@RequestBody InsuranceRequest req) {

        Insurance insurance = new Insurance();
        insurance.setInsuranceCategory(req.getInsuranceCategory());
        insurance.setFarmSize(req.getFarmSize());
        insurance.setFarmLocation(req.getFarmLocation());
        insurance.setCropType(req.getCropType());
        insurance.setCoverageAmount(req.getCoverageAmount());

        insuranceRepo.save(insurance);

        return ResponseEntity.ok("Insurance application submitted successfully");
    }

    // ✅ View pending applications (admin / insurer)
    @GetMapping("/pending")
    public ResponseEntity<List<Insurance>> getPendingInsurance() {
        return ResponseEntity.ok(
                insuranceRepo.findByStatus("PENDING")
        );
    }
}
