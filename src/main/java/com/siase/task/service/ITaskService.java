package com.siase.task.service;

import com.siase.task.dtos.AssignTaskRequestDto;
import com.siase.task.dtos.TaskCreateRequestDto;
import com.siase.task.dtos.TaskResponseDto;
import com.siase.task.dtos.TaskUpdateRequestDto;
import org.springframework.data.domain.Page;

public interface ITaskService {
    TaskResponseDto getById(Long userId, Long id);
    TaskResponseDto updateTask(Long userId, Long id, TaskUpdateRequestDto task);
    void deleteTask(Long userId, Long id);
    TaskResponseDto markCompleted(Long userId, Long id);
    TaskResponseDto assign(Long taskId, Long userId, AssignTaskRequestDto requestDto);
}
