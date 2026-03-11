package com.buildwithgenie.lovable.repository;

import com.buildwithgenie.lovable.entity.Project;
import com.buildwithgenie.lovable.entity.ProjectMember;
import com.buildwithgenie.lovable.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {

    List<ProjectMember> findByIdProjectId(Long projectId);

}
