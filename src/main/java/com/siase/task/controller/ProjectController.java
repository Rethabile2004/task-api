package com.siase.task.controller;

import com.siase.task.dtos.*;
import com.siase.task.service.IProjectService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects")
public class ProjectController {
    private final IProjectService service;

    @GetMapping
    public ResponseEntity<Page<ProjectResponseDto>> getAll(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
            ) {
        Page<ProjectResponseDto> projects = service.getAllProjects(mapFromJwtToLong(jwt), pageNumber, pageSize, sortBy, sortDir);
        return ResponseEntity.ok(projects);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDto> getById(@AuthenticationPrincipal Jwt jwt,@PathVariable @Positive Long id){
        return ResponseEntity.ok(service.getProjectById(id, mapFromJwtToLong(jwt)));
    }

    @PostMapping
    public ResponseEntity<ProjectResponseDto> create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ProjectCreateRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(requestDto, mapFromJwtToLong(jwt)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@AuthenticationPrincipal Jwt jwt, @PathVariable @Positive Long id) {
        service.deleteProject(id,mapFromJwtToLong(jwt));
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponseDto> update(@AuthenticationPrincipal Jwt jwt,@Positive @PathVariable Long id,@Valid @RequestBody ProjectUpdateRequestDto requestDto){
        return ResponseEntity.ok(service.updateProject(id,mapFromJwtToLong(jwt),requestDto));
    }

    @PostMapping("/{projectId}/tasks")
    public ResponseEntity<TaskResponseDto>create(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable @Positive Long projectId,
            @Valid @RequestBody TaskCreateRequestDto task
    ){
        TaskResponseDto newTask = service.createTaskForProject(projectId,mapFromJwtToLong(jwt), task);
        return new ResponseEntity<>(newTask, HttpStatus.CREATED);
    }
    @GetMapping("/{projectId}/tasks")
    public ResponseEntity<Page<TaskResponseDto>>getProjectTasks(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable @Positive Long projectId,
            @RequestParam(required = false) Boolean completed,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10")int pageSize,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ){
        return ResponseEntity.ok(service.getProjectTasks(projectId,mapFromJwtToLong(jwt),pageNumber,pageSize,sortBy,sortDir,completed));
    }
    private Long mapFromJwtToLong(Jwt jwt){
        return Long.valueOf(jwt.getSubject());
    }
}
