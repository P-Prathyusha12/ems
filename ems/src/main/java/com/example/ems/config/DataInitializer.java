package com.example.ems.config;

import com.example.ems.dao.RoleRepository;
import com.example.ems.dao.UserRepository;
import com.example.ems.entity.Role;
import com.example.ems.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.HashSet;

@Component
@Order(1)
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    @Transactional
    public void run(String... args) throws Exception {
        try {
            // Create roles if not exist
            if (roleRepository.count() == 0) {
                System.out.println("Creating default roles...");
                Role adminRole = new Role(null, "ADMIN");
                Role userRole = new Role(null, "USER");
                roleRepository.save(adminRole);
                roleRepository.save(userRole);
                System.out.println("Default roles created successfully! ADMIN ID: " + adminRole.getId() + ", USER ID: " + userRole.getId());
            } else {
                System.out.println("Roles already exist. Count: " + roleRepository.count());
                roleRepository.findAll().forEach(role -> System.out.println("Role: " + role.getName()));
            }
            
            // Create admin user if not exist
            if (!userRepository.existsByUsername("admin")) {
                System.out.println("Creating admin user...");
                Role adminRole = roleRepository.findByName("ADMIN")
                    .orElseThrow(() -> new RuntimeException("ADMIN role not found"));
                
                User admin = User.builder()
                    .username("admin")
                    .email("admin@example.com")
                    .password(passwordEncoder.encode("admin123"))
                    .roles(new HashSet<>(Arrays.asList(adminRole)))
                    .build();
                
                userRepository.save(admin);
                System.out.println("Admin user created successfully! Username: admin, Password: admin123");
            } else {
                System.out.println("Admin user already exists");
            }
            
            // Create a normal user for testing
            if (!userRepository.existsByUsername("user")) {
                System.out.println("Creating normal user...");
                Role userRole = roleRepository.findByName("USER")
                    .orElseThrow(() -> new RuntimeException("USER role not found"));
                
                User normalUser = User.builder()
                    .username("user")
                    .email("user@example.com")
                    .password(passwordEncoder.encode("user123"))
                    .roles(new HashSet<>(Arrays.asList(userRole)))
                    .build();
                
                userRepository.save(normalUser);
                System.out.println("Normal user created successfully! Username: user, Password: user123");
            }
        } catch (Exception e) {
            System.err.println("Error initializing data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}