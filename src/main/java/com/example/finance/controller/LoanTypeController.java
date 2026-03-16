package com.example.finance.controller;

import com.example.finance.model.LoanTypeEntity;
import com.example.finance.repository.LoanTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/loan-types")
public class LoanTypeController {

    @Autowired
    private LoanTypeRepository repo;

    @GetMapping
    public List<LoanTypeEntity> getAll() {
        return repo.findAll();
    }
}