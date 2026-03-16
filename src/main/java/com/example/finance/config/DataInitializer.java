package com.example.finance.config;

import com.example.finance.model.Crop;
import com.example.finance.model.Role;
import com.example.finance.model.User;
import com.example.finance.repository.CropRepository;
import com.example.finance.repository.RoleRepository;
import com.example.finance.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CropRepository cropRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           CropRepository cropRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.cropRepository = cropRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // 1️⃣ Create Roles
        Role superAdminRole = roleRepository.findByName("ROLE_SUPER_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_SUPER_ADMIN")));

        Role farmerRole = roleRepository.findByName("ROLE_FARMER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_FARMER")));

        Role officerRole = roleRepository.findByName("ROLE_FINANCIAL_OFFICER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_FINANCIAL_OFFICER")));

        // 2️⃣ Create Crops (used in signup dropdown)
        String[] crops = {"Maize", "Beans", "Rice", "Wheat", "Cassava"};

        for (String cropName : crops) {
            if (!cropRepository.existsByCropName(cropName)) {
                cropRepository.save(new Crop(cropName));
            }
        }


        // 3️⃣ Create Super Admin (ONLY ONCE)
        if (!userRepository.existsByEmail("mutesamusoni@gmail.com")) {
            User admin = new User();
            admin.setFullName("System Super Admin");
            admin.setEmail("mutesamusoni@gmail.com");
            admin.setPhone("0784239483");
            admin.setFarmLocation("SYSTEM");
            admin.setPassword(passwordEncoder.encode("Admin@123"));
            admin.setRole(superAdminRole);

            userRepository.save(admin);
        }
    }
}
