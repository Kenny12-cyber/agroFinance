package com.example.finance.controller;

import com.example.finance.model.User;
import com.example.finance.model.Role;
import com.example.finance.repository.UserRepository;
import com.example.finance.repository.RoleRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/create-officer")
    public User createOfficer(@RequestBody User user){

        // find financial officer role
        Role role = roleRepo.findByName("ROLE_FINANCIAL_OFFICER")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        // encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // assign role
        user.setRole(role);

        // save officer
        return userRepo.save(user);
    }
}