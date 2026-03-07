package com.buildwithgenie.lovable.dto.project;

import com.buildwithgenie.lovable.dto.auth.UserProfileResponse;

import java.time.Instant;

public record ProjectResponse(
        Long id,
        Long name,
        Instant createdAt,
        Instant updatedAt,
        UserProfileResponse owner
) {
}
