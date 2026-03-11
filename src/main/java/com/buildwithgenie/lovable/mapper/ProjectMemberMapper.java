package com.buildwithgenie.lovable.mapper;

import com.buildwithgenie.lovable.dto.member.MemberResponse;
import com.buildwithgenie.lovable.entity.ProjectMember;
import com.buildwithgenie.lovable.entity.ProjectMemberId;
import com.buildwithgenie.lovable.entity.User;
import com.buildwithgenie.lovable.enums.ProjectMemberRole;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;


@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {

    @Mapping(target = "userId", source = "id")
    @Mapping(target = "role", constant = "OWNER")
    MemberResponse toProjectMemberResponseFromOwner(User owner);

    @Mapping(target = "userId", source = "id.userId")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "name", source = "user.name")
    @Mapping(target = "avatarUrl", source = "user.avatarUrl")
    MemberResponse toProjectMemberResponseFromMember(ProjectMember projectMember);
}
