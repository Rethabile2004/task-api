package com.siase.task.service.impl;

import com.siase.task.dtos.ProjectCreateRequestDto;
import com.siase.task.dtos.ProjectResponseDto;
import com.siase.task.dtos.ProjectUpdateRequestDto;
import com.siase.task.entity.Project;
import com.siase.task.repository.ProjectRepository;
import com.siase.task.repository.UserRepository;
import com.siase.task.service.IProjectService;
import com.siase.task.shared.constants.ApplicationConstants;
import com.siase.task.shared.exception.ProjectNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements IProjectService {
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    @Override
    public Page<ProjectResponseDto> getAllProjects(Long ownerId, int pageNumber, int pageSize, String sortBy, String sortDir) {
        if(!ApplicationConstants.ALLOWED_PROJECT_SORT_FIELDS.contains(sortBy)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot sort by " + sortBy);
        }
        if (!sortDir.equalsIgnoreCase("asc") && !sortDir.equalsIgnoreCase("desc")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "sortDir must be asc or desc");
        }
        int safePageSize = Math.clamp(pageSize, 1, 20);

        int safePageNumber = Math.max(pageNumber, 0);
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(safePageNumber, safePageSize, sort);

        return projectRepository.findByOwnerId(ownerId, pageable).map(this::mapProjectToDto);
    }

    @Override
    public ProjectResponseDto getProjectById(Long id, Long ownerId) {
        Project project = getProjectFromRepo(id, ownerId);
        return mapProjectToDto(project);
    }

    @Override
    public void deleteProject(Long id, Long ownerId) {
        Project project = getProjectFromRepo(id, ownerId);
        projectRepository.delete(project);
    }

    @Override
    public ProjectResponseDto updateProject(Long id, Long ownerId, ProjectUpdateRequestDto dto) {
        Project project = getProjectFromRepo(id, ownerId);
        project.setName(dto.name());
        return mapProjectToDto(projectRepository.save(project));
    }

    @Override
    public ProjectResponseDto createProject(ProjectCreateRequestDto createRequestDto, Long ownerId) {
        Project newProject = projectRepository.save(new Project(null,createRequestDto.name(),userRepository.getReferenceById(ownerId)));
        return mapProjectToDto(newProject);
    }

    private ProjectResponseDto mapProjectToDto(Project project){
        return new ProjectResponseDto(project.getId(), project.getName());
    }

    private Project getProjectFromRepo(Long id,Long ownerId){
        return  projectRepository.findByIdAndOwnerId(id,ownerId).orElseThrow(
                ()->new ProjectNotFoundException(id));
    }
}
