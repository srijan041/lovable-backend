package com.buildwithgenie.lovable.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user
        ) {
}
