package com.buildwithgenie.lovable.dto.project;

import java.time.Instant;

public record ProjectSummaryResponse(
        Long id,
        Long name,
        Instant createdAt,
        Instant updatedAt
) {
}
