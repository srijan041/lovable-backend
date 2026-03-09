package com.buildwithgenie.lovable.mapper;

import com.buildwithgenie.lovable.dto.project.ProjectResponse;
import com.buildwithgenie.lovable.dto.project.ProjectSummaryResponse;
import com.buildwithgenie.lovable.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);

    @Mapping(source = "name", target = "projectName")
    ProjectSummaryResponse toProjectSummaryResponse(Project project);

    List<ProjectSummaryResponse> toListOfProjectSummaryResponse(List<Project> projects);
}
