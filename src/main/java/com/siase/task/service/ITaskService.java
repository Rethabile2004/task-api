package com.siase.task.service;

import com.siase.task.dtos.TaskCreateRequestDto;
import com.siase.task.dtos.TaskResponseDto;
import com.siase.task.dtos.TaskUpdateRequestDto;
import org.springframework.data.domain.Page;

public interface ITaskService {
    TaskResponseDto getById(Long userId, Long id);
    TaskResponseDto createTask(Long userId, TaskCreateRequestDto task);
    TaskResponseDto updateTask(Long userId, Long id, TaskUpdateRequestDto task);
    void deleteTask(Long userId, Long id);
    Page<TaskResponseDto> getAllTask(Long userId, Boolean completed, int pageNumber, int pageSize, String sortBy, String sortDir);
    TaskResponseDto markCompleted(Long userId, Long id);
}
