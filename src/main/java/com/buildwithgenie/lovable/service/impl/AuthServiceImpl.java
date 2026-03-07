package com.buildwithgenie.lovable.service.impl;

import com.buildwithgenie.lovable.dto.auth.AuthResponse;
import com.buildwithgenie.lovable.dto.auth.LoginRequest;
import com.buildwithgenie.lovable.dto.auth.SignupRequest;
import com.buildwithgenie.lovable.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse signup(SignupRequest request) {
        return null;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
