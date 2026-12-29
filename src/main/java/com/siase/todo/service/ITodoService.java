package com.siase.todo.service;

import com.siase.todo.dtos.CreateTodoRequest;
import com.siase.todo.dtos.TodoResponseDto;
import com.siase.todo.dtos.UpdateTodoRequest;

import java.util.List;

public interface ITodoService {
    TodoResponseDto getById(Long id);
    TodoResponseDto createTodo(CreateTodoRequest todo);
    TodoResponseDto updateTodo(Long id, UpdateTodoRequest todo) throws Exception;
    void deleteTodo(Long id);
    List<TodoResponseDto>getAllTodos();
    TodoResponseDto markCompleted(Long id);
}
