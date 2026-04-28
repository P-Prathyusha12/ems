package com.example.ems.service;

import com.example.ems.request.LoginRequest;
import com.example.ems.request.RegisterRequest;
import java.util.Map;

public interface AuthService {
    Map<String, String> login(LoginRequest loginRequest);
    String register(RegisterRequest registerRequest);
}