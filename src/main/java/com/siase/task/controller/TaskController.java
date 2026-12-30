package com.siase.task.controller;

import com.siase.task.dtos.TaskCreateRequestDto;
import com.siase.task.dtos.TaskResponseDto;
import com.siase.task.dtos.TaskUpdateRequestDto;
import com.siase.task.service.ITaskService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tasks")
public class TaskController {
    private final ITaskService service;

    @GetMapping
    public ResponseEntity<Page<TaskResponseDto>> getAll(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(required = false) Boolean completed,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10")int pageSize,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        Long userId=Long.valueOf(jwt.getSubject());
        return ResponseEntity.ok(service.getAllTask(userId,completed,pageNumber,pageSize,sortBy,sortDir));
    }
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto>getById(@AuthenticationPrincipal Jwt jwt, @PathVariable @Positive Long id){
        return ResponseEntity.ok(service.getById(mapFromJwtToLong(jwt), id));
    }
    @PostMapping
    public ResponseEntity<TaskResponseDto>create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody TaskCreateRequestDto task){
        TaskResponseDto newTask = service.createTask(mapFromJwtToLong(jwt), task);
        return new ResponseEntity<>(newTask, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto>update(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @Valid @RequestBody TaskUpdateRequestDto task) {
        TaskResponseDto newTask = service.updateTask(mapFromJwtToLong(jwt), id, task);
        return ResponseEntity.ok(newTask);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<TaskResponseDto>delete(@AuthenticationPrincipal Jwt jwt, @PathVariable @Positive Long id){
        service.deleteTask(mapFromJwtToLong(jwt), id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponseDto>markCompleted(@AuthenticationPrincipal Jwt jwt, @PathVariable @Positive Long id)  {
        TaskResponseDto newTask = service.markCompleted(mapFromJwtToLong(jwt),id);
        return new ResponseEntity<>(newTask, HttpStatus.OK);
    }
    private Long mapFromJwtToLong(Jwt jwt){
        return Long.valueOf(jwt.getSubject());
    }
}
