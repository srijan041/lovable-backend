package com.buildwithgenie.lovable.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
