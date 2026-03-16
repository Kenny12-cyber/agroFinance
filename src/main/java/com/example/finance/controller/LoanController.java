package com.example.finance.controller;


import com.example.finance.dto.LoanRequest;
import com.example.finance.model.Loan;
import com.example.finance.model.LoanStatus;
import com.example.finance.model.LoanTypeEntity;
import com.example.finance.model.User;
import com.example.finance.repository.LoanRepository;
import com.example.finance.repository.LoanTypeRepository;
import com.example.finance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanRepository loanRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private LoanTypeRepository loanTypeRepository;

    @PostMapping("/apply")
    public ResponseEntity<?> applyForLoan(
            @RequestBody LoanRequest request,
            org.springframework.security.core.Authentication authentication
    ) {

        String email = authentication.getName();   // logged-in email

        User farmer = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LoanTypeEntity loanTypeEntity = loanTypeRepository
                .findByName(request.getLoanType())
                .orElseThrow(() ->
                        new RuntimeException("Invalid loan type")
                );

        Loan loan = new Loan();
        loan.setLoanType(loanTypeEntity);
        loan.setLoanAmount(request.getLoanAmount());
        loan.setRepaymentPeriod(request.getRepaymentPeriod());
        loan.setPurpose(request.getPurpose());
        loan.setFarmSize(request.getFarmSize());
        loan.setFarmLocation(request.getFarmLocation());

        // ✅ THIS IS THE IMPORTANT FIX
        loan.setFarmer(farmer);

        loan.setStatus(LoanStatus.PENDING);

        loanRepository.save(loan);

        return ResponseEntity.ok("Loan application submitted successfully");
    }
}