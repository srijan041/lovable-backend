package com.buildwithgenie.lovable.service;

import com.buildwithgenie.lovable.dto.member.InviteMemberRequest;
import com.buildwithgenie.lovable.dto.member.MemberResponse;
import com.buildwithgenie.lovable.dto.member.UpdateMemberRoleRequest;
import com.buildwithgenie.lovable.entity.ProjectMember;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ProjectMemberService {
    List<ProjectMember>  getProjectMembers(Long projectId, Long userId);    // TODO: Check if ProjectMember or MemberResponse

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
