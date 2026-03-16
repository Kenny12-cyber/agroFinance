package com.example.finance.controller;

import com.example.finance.model.Crop;
import com.example.finance.repository.CropRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/crops")
@CrossOrigin(origins = "http://localhost:5173")
public class CropController {

    @Autowired
    private CropRepository cropRepo;

    @GetMapping
    public List<Crop> getAllCrops() {
        return cropRepo.findAll();
    }
}
