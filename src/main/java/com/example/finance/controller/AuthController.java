package com.example.finance.controller;

import com.example.finance.dto.LoginRequest;
import com.example.finance.dto.RegisterRequest;
import com.example.finance.model.Crop;
import com.example.finance.model.Role;
import com.example.finance.model.User;
import com.example.finance.repository.CropRepository;
import com.example.finance.repository.RoleRepository;
import com.example.finance.repository.UserRepository;
import com.example.finance.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // ===================== DEPENDENCIES =====================

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private CropRepository cropRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 🔐 NEW
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // ===================== REGISTER =====================

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {

        if (userRepo.findByEmail(req.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        Role farmerRole = roleRepo.findByName("ROLE_FARMER")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        Crop crop = cropRepo.findById(req.getPrimaryCropId())
                .orElseThrow(() -> new RuntimeException("Crop not found"));

        User user = new User();
        user.setFullName(req.getFullName());
        user.setEmail(req.getEmail());
        user.setPhone(req.getPhone());
        user.setFarmLocation(req.getFarmLocation());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(farmerRole);
        user.setPrimaryCrop(crop);

        userRepo.save(user);

        return ResponseEntity.ok("Registration successful");
    }

    // ===================== LOGIN (JWT ENABLED) =====================

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        // Authenticate using Spring Security
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getEmail(),
                        req.getPassword()
                )
        );

        // Generate JWT
        String token = jwtUtil.generateToken(req.getEmail());

        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful",
                        "token", token,
                        "role", user.getRole().getName()
                )
        );
    }
}
