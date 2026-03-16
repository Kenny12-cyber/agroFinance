package com.example.finance.controller;

import com.example.finance.model.Insurance;
import com.example.finance.model.Loan;
import com.example.finance.repository.InsuranceRepository;
import com.example.finance.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/loan-management")
public class AdminController {

    @Autowired
    LoanRepository loanRepository;

    @Autowired
    InsuranceRepository insuranceRepository;

    // View all loans
    @GetMapping("/loans")
    public List<Loan> getAllLoans(){
        return loanRepository.findAll();
    }

    // View all insurance
    @GetMapping("/insurance")
    public List<Insurance> getAllInsurance(){
        return insuranceRepository.findAll();
    }

}