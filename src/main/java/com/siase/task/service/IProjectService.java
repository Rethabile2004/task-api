package com.siase.task.service;

import com.siase.task.dtos.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IProjectService {
    Page<ProjectResponseDto> getAllProjects(Long ownerId,int pageNumber,int pageSize, String sortBy,String sortDir);
    TaskResponseDto createTaskForProject(Long project_id, Long ownerId, TaskCreateRequestDto requestDto);
    List<TaskResponseDto> getProjectTasks(Long projectId,Long ownerId);
    ProjectResponseDto getProjectById(Long id,Long ownerId);
    void deleteProject(Long id, Long ownerId);
    ProjectResponseDto updateProject(Long id, Long ownerId, ProjectUpdateRequestDto dto);
    ProjectResponseDto createProject(ProjectCreateRequestDto createRequestDto,Long ownerId);
}
