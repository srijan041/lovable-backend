package com.buildwithgenie.lovable.dto.member;

import com.buildwithgenie.lovable.enums.ProjectMemberRole;

import java.time.Instant;

public record MemberResponse(
        Long userId,
        String email,
        String name,
        String avatarUrl,
        ProjectMemberRole role,
        Instant invitedAt,
        Instant acceptedAt
) {
}
