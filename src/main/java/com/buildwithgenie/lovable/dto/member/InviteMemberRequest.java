package com.buildwithgenie.lovable.dto.member;

import com.buildwithgenie.lovable.enums.ProjectMemberRole;

public record InviteMemberRequest(
        String email,
        ProjectMemberRole role
) {
}
