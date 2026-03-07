package com.buildwithgenie.lovable.service;

import com.buildwithgenie.lovable.dto.auth.AuthResponse;
import com.buildwithgenie.lovable.dto.auth.LoginRequest;
import com.buildwithgenie.lovable.dto.auth.SignupRequest;
import org.jspecify.annotations.Nullable;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
