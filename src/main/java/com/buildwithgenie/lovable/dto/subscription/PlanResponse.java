package com.buildwithgenie.lovable.dto.subscription;

public record PlanResponse(
        Long id,
        String name,
        Integer maxProjects,
        Integer maxTokensPerDay,    // change to overall max tokens later
        Boolean unlimitedAi,
        String price
) {
}
