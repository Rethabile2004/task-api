package com.siase.todo.service.impl;

import com.siase.todo.dtos.CreateTodoRequest;
import com.siase.todo.dtos.TodoResponseDto;
import com.siase.todo.dtos.UpdateTodoRequest;
import com.siase.todo.entity.Todo;
import com.siase.todo.repository.TodoRepository;
import com.siase.todo.service.ITodoService;
import com.siase.todo.shared.exception.TodoNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements ITodoService {
    private final TodoRepository repo;
    @Override
    public TodoResponseDto getById(Long id) {
        Todo todo = repo.findById(id).orElseThrow(
                ()->new TodoNotFoundException(id)
        );
        return mapToDto(todo);
    }
    @Override
    public TodoResponseDto createTodo(CreateTodoRequest todo) {
        Todo newTodo=repo.save(new Todo(null,todo.title(),todo.description(),false));
        return mapToDto(newTodo);
    }
    @Override
    public TodoResponseDto updateTodo(Long id, UpdateTodoRequest todo) {
        Todo existing = repo.findById(id).orElseThrow(
                ()->new TodoNotFoundException(id)
        );
        existing.setTitle(todo.title());
        existing.setDescription(todo.description());
        existing.setCompleted(todo.completed());
        return mapToDto(repo.save(existing));
    }
    @Override
    public void deleteTodo(Long id) {
        Todo todo = repo.findById(id).orElseThrow(
                ()->new TodoNotFoundException(id)
        );
        repo.delete(todo);
    }
    @Override
    public List<TodoResponseDto> getAllTodos() {
        return repo.findAll().stream().map(this::mapToDto).toList();
    }
    @Override
    public TodoResponseDto markCompleted(Long id) {
        Todo todo = repo.findById(id).orElseThrow(
                ()->new TodoNotFoundException(id)
        );
        todo.setCompleted(!todo.getCompleted());
        return mapToDto(repo.save(todo));
    }
    private TodoResponseDto mapToDto(Todo todo){
        return new TodoResponseDto(todo.getId(), todo.getTitle(), todo.getDescription(), todo.getCompleted());
    }
}
