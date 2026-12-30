package com.siase.todo.service.impl;

import com.siase.todo.dtos.CreateTodoRequest;
import com.siase.todo.dtos.TodoResponseDto;
import com.siase.todo.dtos.UpdateTodoRequest;
import com.siase.todo.entity.Todo;
import com.siase.todo.entity.User;
import com.siase.todo.repository.TodoRepository;
import com.siase.todo.repository.UserRepository;
import com.siase.todo.service.ITodoService;
import com.siase.todo.shared.exception.TodoNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import static com.siase.todo.shared.constants.ApplicationConstants.ALLOWED_SORT_FIELDS;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements ITodoService {
    private final TodoRepository todoRepository;
    private final UserRepository userRepository;
    @Override
    public TodoResponseDto getById(Long userId,Long id) {
        Todo todo = todoRepository.findByIdAndOwnerId(id, userId).orElseThrow(
                () -> new TodoNotFoundException(id)
        );
        return mapToDto(todo);
    }
    @Override
    public TodoResponseDto createTodo(Long userId,CreateTodoRequest todo) {
        Todo newTodo= todoRepository.save(new Todo(null,todo.title(),todo.description(),false,getUserById(userId)));
        return mapToDto(newTodo);
    }
    @Override
    public TodoResponseDto updateTodo(Long userId,Long id, UpdateTodoRequest todo) {
        Todo existing = todoRepository.findByIdAndOwnerId(id, userId).orElseThrow(
                () -> new TodoNotFoundException(id)
        );
        existing.setTitle(todo.title());
        existing.setDescription(todo.description());
        existing.setCompleted(todo.completed());
        return mapToDto(todoRepository.save(existing));
    }
    @Override
    public void deleteTodo(Long userId,Long id) {
        Todo todo = todoRepository.findByIdAndOwnerId(id,userId).orElseThrow(
                ()->new TodoNotFoundException(id)
        );
        todoRepository.delete(todo);
    }

    @Override
    public Page<TodoResponseDto> getAllTodos(Long userId, Boolean completed, int pageNumber, int pageSize, String sortBy, String sortDir) {
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Cannot sort by: " + sortBy);
        }

        if (!sortDir.equalsIgnoreCase("asc") && !sortDir.equalsIgnoreCase("desc")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "sortDir must be asc or desc");
        }

        int safePageSize = Math.min(Math.max(pageSize, 1), 20);

        int safePageNumber = Math.max(pageNumber, 0);

        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(safePageNumber, safePageSize, sort);

        Page<Todo> page = completed == null
                ? todoRepository.findByOwnerId(userId, pageable)
                : todoRepository.findByOwnerIdAndCompleted(userId, completed, pageable);

        return page.map(this::mapToDto);
    }

    @Override
    public TodoResponseDto markCompleted(Long userId, Long id) {

        Todo todo = todoRepository.findByIdAndOwnerId(id, userId).orElseThrow(
                () -> new TodoNotFoundException(id)
        );
        todo.setCompleted(!todo.getCompleted());
        return mapToDto(todoRepository.save(todo));
    }
    private User getUserById(Long id){
        return userRepository.getReferenceById(id);
    }
    private TodoResponseDto mapToDto(Todo todo){
        return new TodoResponseDto(todo.getId(), todo.getTitle(), todo.getDescription(), todo.getCompleted());
    }
}
