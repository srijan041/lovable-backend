package com.buildwithgenie.lovable.mapper;

import com.buildwithgenie.lovable.dto.project.ProjectResponse;
import com.buildwithgenie.lovable.entity.Project;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);
}
