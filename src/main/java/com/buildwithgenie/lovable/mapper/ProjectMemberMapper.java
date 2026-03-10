package com.buildwithgenie.lovable.mapper;

import com.buildwithgenie.lovable.dto.member.MemberResponse;
import com.buildwithgenie.lovable.entity.ProjectMember;
import com.buildwithgenie.lovable.entity.User;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {

    MemberResponse toProjectMemberResponseFromOwner(User owner);

    MemberResponse toProjectMemberResponseFromMember(ProjectMember projectMember);
}
