package com.siase.todo.service;

import com.siase.todo.dtos.CreateTodoRequest;
import com.siase.todo.dtos.TodoResponseDto;
import com.siase.todo.dtos.UpdateTodoRequest;
import org.springframework.data.domain.Page;

public interface ITodoService {
    TodoResponseDto getById(Long id);
    TodoResponseDto createTodo(CreateTodoRequest todo);
    TodoResponseDto updateTodo(Long id, UpdateTodoRequest todo);
    void deleteTodo(Long id);
    Page<TodoResponseDto> getAllTodos(Boolean completed,int pageNumber,int pageSize,String sortBy,String sortDir);
    TodoResponseDto markCompleted(Long id);
}
