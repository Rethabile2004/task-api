package com.siase.todo.service;

import com.siase.todo.dtos.CreateTodoRequest;
import com.siase.todo.dtos.TodoResponseDto;
import com.siase.todo.dtos.UpdateTodoRequest;
import org.springframework.data.domain.Page;

public interface ITodoService {
    TodoResponseDto getById(Long userId,Long id);
    TodoResponseDto createTodo(Long userId,CreateTodoRequest todo);
    TodoResponseDto updateTodo(Long userId,Long id, UpdateTodoRequest todo);
    void deleteTodo(Long userId,Long id);
    Page<TodoResponseDto> getAllTodos(Long userId,Boolean completed,int pageNumber,int pageSize,String sortBy,String sortDir);
    TodoResponseDto markCompleted(Long userId,Long id);
}
