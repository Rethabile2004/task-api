package com.siase.task.service;

import com.siase.task.dtos.ProjectCreateRequestDto;
import com.siase.task.dtos.ProjectResponseDto;
import com.siase.task.dtos.ProjectUpdateRequestDto;
import org.springframework.data.domain.Page;

public interface IProjectService {
    Page<ProjectResponseDto> getAllProjects(Long ownerId,int pageNumber,int pageSize, String sortBy,String sortDir);
    ProjectResponseDto getProjectById(Long id,Long ownerId);
    void deleteProject(Long id,Long ownerId);
    ProjectResponseDto updateProject(Long id, Long ownerId, ProjectUpdateRequestDto dto);
    ProjectResponseDto createProject(ProjectCreateRequestDto createRequestDto,Long ownerId);
}
