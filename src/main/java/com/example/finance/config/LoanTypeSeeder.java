package com.example.finance.config;

import com.example.finance.model.LoanTypeEntity;
import com.example.finance.repository.LoanTypeRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LoanTypeSeeder {

    @Autowired
    private LoanTypeRepository repo;

    @PostConstruct
    public void seed() {
        if (repo.count() == 0) {
            repo.save(new LoanTypeEntity("CROP_PRODUCTION"));
            repo.save(new LoanTypeEntity("EQUIPMENT_PURCHASE"));
            repo.save(new LoanTypeEntity("LIVESTOCK_INVESTMENT"));
        }
    }
}