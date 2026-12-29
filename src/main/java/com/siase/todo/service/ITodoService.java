package com.siase.todo.service;

import com.siase.todo.entity.Todo;

import java.util.List;

public interface ITodoService {
    Todo getById(Long id);
    Todo createTodo(Todo todo);
    Todo updateTodo(Long id,Todo todo) throws Exception;
    void deleteTodo(Long id);
    List<Todo>getAllTodos();
    Todo markCompleted(Long id);
}
