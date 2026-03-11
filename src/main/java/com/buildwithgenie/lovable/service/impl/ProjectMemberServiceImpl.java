package com.buildwithgenie.lovable.service.impl;

import com.buildwithgenie.lovable.dto.member.InviteMemberRequest;
import com.buildwithgenie.lovable.dto.member.MemberResponse;
import com.buildwithgenie.lovable.dto.member.UpdateMemberRoleRequest;
import com.buildwithgenie.lovable.entity.Project;
import com.buildwithgenie.lovable.entity.ProjectMember;
import com.buildwithgenie.lovable.entity.ProjectMemberId;
import com.buildwithgenie.lovable.entity.User;
import com.buildwithgenie.lovable.mapper.ProjectMemberMapper;
import com.buildwithgenie.lovable.repository.ProjectMemberRepository;
import com.buildwithgenie.lovable.repository.ProjectRepository;
import com.buildwithgenie.lovable.repository.UserRepository;
import com.buildwithgenie.lovable.service.ProjectMemberService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Transactional
public class ProjectMemberServiceImpl implements ProjectMemberService {

    ProjectMemberRepository projectMemberRepository;
    ProjectRepository projectRepository;
    ProjectMemberMapper projectMemberMapper;
    UserRepository userRepository;

    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        Project project = getAccissibleProjectById(projectId, userId);

        List<MemberResponse> memberResponseList = new ArrayList<>();
        memberResponseList.add(projectMemberMapper.toProjectMemberResponseFromOwner(project.getOwner()));
        memberResponseList.addAll(
                projectMemberRepository.findByIdProjectId(projectId)
                        .stream()
                        .map(projectMemberMapper::toProjectMemberResponseFromMember)
                        .toList());

        return  memberResponseList;
    }

    @Override
    public MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId) {
        Project project = getAccissibleProjectById(projectId, userId);

        if(!project.getOwner().getId().equals(userId))
            throw new RuntimeException("Only owner have invite permission");

        User invitee = userRepository.findByEmail(request.email());

        if(invitee == null)
            throw new RuntimeException("No user found by email:" + request.email());

        if(invitee.getId().equals(userId))
            throw new RuntimeException("Cannot invite yourself");

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, invitee.getId());

        if(projectMemberRepository.existsById(projectMemberId))
            throw  new RuntimeException("Already a member. Unable to invite.");

        User inviter = userRepository.findById(userId).orElseThrow();

        ProjectMember projectMember = ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(invitee)
                .role(request.role())
                .invitedAt(Instant.now())
                .invitedBy(inviter)
                .build();

        projectMemberRepository.save(projectMember);

        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId) {
        Project project = getAccissibleProjectById(projectId, userId);

        if(!project.getOwner().getId().equals(userId))
            throw new RuntimeException("Cannot change owner permissions");

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        ProjectMember projectMember = projectMemberRepository.findById(projectMemberId).orElseThrow();
        projectMember.setRole(request.role());
        projectMemberRepository.save(projectMember);

        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public void removeProjectMember(Long projectId, Long memberId, Long userId) {
        Project project = getAccissibleProjectById(projectId, userId);

        if(!project.getOwner().getId().equals(userId))
            throw new RuntimeException("No permissions");

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        if(!projectMemberRepository.existsById(projectMemberId))
            throw new RuntimeException("Not a member");

        projectMemberRepository.deleteById(projectMemberId);
    }


    ///     INTERNAL FUNCTIONS
    ///
    ///
    public Project getAccissibleProjectById(Long projectId, Long userId) {
        return projectRepository.findAccessibleProjectById(projectId, userId).orElseThrow();

    }
}
