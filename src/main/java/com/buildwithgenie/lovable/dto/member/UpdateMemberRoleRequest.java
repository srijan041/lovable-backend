package com.buildwithgenie.lovable.dto.member;

import com.buildwithgenie.lovable.enums.ProjectMemberRole;

public record UpdateMemberRoleRequest(
        ProjectMemberRole role
) {
}
