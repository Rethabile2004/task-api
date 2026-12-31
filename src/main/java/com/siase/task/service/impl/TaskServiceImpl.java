package com.siase.task.service.impl;

import com.siase.task.dtos.TaskCreateRequestDto;
import com.siase.task.dtos.TaskResponseDto;
import com.siase.task.dtos.TaskUpdateRequestDto;
import com.siase.task.entity.Task;
import com.siase.task.entity.User;
import com.siase.task.repository.TaskRepository;
import com.siase.task.repository.UserRepository;
import com.siase.task.service.ITaskService;
import com.siase.task.shared.exception.TaskNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import static com.siase.task.shared.constants.ApplicationConstants.ALLOWED_TASK_SORT_FIELDS;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements ITaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    @Override
    public TaskResponseDto getById(Long userId, Long id) {
        Task task = taskRepository.findByIdAndOwnerId(id, userId).orElseThrow(
                () -> new TaskNotFoundException(id)
        );
        return mapToDto(task);
    }
    @Override
    public TaskResponseDto createTask(Long userId, TaskCreateRequestDto task) {
        Task newTask= taskRepository.save(new Task(null,task.title(),task.description(),false,getUserById(userId)));
        return mapToDto(newTask);
    }
    @Override
    public TaskResponseDto updateTask(Long userId, Long id, TaskUpdateRequestDto task) {
        Task existing = taskRepository.findByIdAndOwnerId(id, userId).orElseThrow(
                () -> new TaskNotFoundException(id)
        );
        existing.setTitle(task.title());
        existing.setDescription(task.description());
        existing.setCompleted(task.completed());
        return mapToDto(taskRepository.save(existing));
    }
    @Override
    public void deleteTask(Long userId, Long id) {
        Task task = taskRepository.findByIdAndOwnerId(id,userId).orElseThrow(
                ()->new TaskNotFoundException(id)
        );
        taskRepository.delete(task);
    }

    @Override
    public Page<TaskResponseDto> getAllTask(Long userId, Boolean completed, int pageNumber, int pageSize, String sortBy, String sortDir) {
        if (!ALLOWED_TASK_SORT_FIELDS.contains(sortBy)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Cannot sort by: " + sortBy);
        }

        if (!sortDir.equalsIgnoreCase("asc") && !sortDir.equalsIgnoreCase("desc")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "sortDir must be asc or desc");
        }

        int safePageSize = Math.clamp(pageSize, 1, 20);

        int safePageNumber = Math.max(pageNumber, 0);

        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(safePageNumber, safePageSize, sort);

        Page<Task> page = completed == null
                ? taskRepository.findByOwnerId(userId, pageable)
                : taskRepository.findByOwnerIdAndCompleted(userId, completed, pageable);

        return page.map(this::mapToDto);
    }

    @Override
    public TaskResponseDto markCompleted(Long userId, Long id) {

        Task task = taskRepository.findByIdAndOwnerId(id, userId).orElseThrow(
                () -> new TaskNotFoundException(id)
        );
        task.setCompleted(!task.getCompleted());
        return mapToDto(taskRepository.save(task));
    }
    private User getUserById(Long id){
        return userRepository.getReferenceById(id);
    }
    private TaskResponseDto mapToDto(Task task){
        return new TaskResponseDto(task.getId(), task.getTitle(), task.getDescription(), task.getCompleted());
    }
}
