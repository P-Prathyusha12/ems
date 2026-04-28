package com.example.ems.serviceimpl;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.ems.dao.RoleRepository;
import com.example.ems.dao.UserRepository;
import com.example.ems.entity.Role;
import com.example.ems.entity.User;
import com.example.ems.request.LoginRequest;
import com.example.ems.request.RegisterRequest;
import com.example.ems.security.CustomUserDetailsService;
import com.example.ems.service.AuthService;
import com.example.ems.util.JwtUtil;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public Map<String, String> login(LoginRequest loginRequest) {
        // Authenticate the user
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(),
                loginRequest.getPassword()
            )
        );
        
        // Generate JWT token
        UserDetails userDetails = customUserDetailsService.loadUserByUsername(loginRequest.getUsername());
        String jwt = jwtUtil.generateToken(userDetails);
        
        // Prepare response
        Map<String, String> response = new HashMap<>();
        response.put("token", jwt);
        response.put("type", "Bearer");
        response.put("username", loginRequest.getUsername());
        
        return response;
    }
    
    @Override
    public String register(RegisterRequest registerRequest) {
        // Check if username already exists
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new RuntimeException("Username is already taken!");
        }
        
        // Check if email already exists
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }
        
        // Create new user - using no-args constructor
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        
        // Assign USER role
        Set<Role> roles = new HashSet<>();
        Role userRole = roleRepository.findByName("USER")
            .orElseThrow(() -> new RuntimeException("Role 'USER' not found. Please ensure the database is initialized."));
        roles.add(userRole);
        user.setRoles(roles);
        
        // Save user to database
        userRepository.save(user);
        
        return "User registered successfully!";
    }
}