package com.siase.todo.service.impl;

import com.siase.todo.dtos.CreateTodoRequest;
import com.siase.todo.dtos.TodoResponseDto;
import com.siase.todo.dtos.UpdateTodoRequest;
import com.siase.todo.entity.Todo;
import com.siase.todo.repository.TodoRepository;
import com.siase.todo.service.ITodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements ITodoService {
    private final TodoRepository repo;
    @Override
    public TodoResponseDto getById(Long id) {
        Optional<Todo> todo = repo.findById(id);
        if (todo.isEmpty()) {
            return null;
        }
        return mapToDto(todo.get());
    }

    @Override
    public TodoResponseDto createTodo(CreateTodoRequest todo) {
        Todo newTodo=repo.save(new Todo(null,todo.title(),todo.description(),false));
        return mapToDto(newTodo);
    }

    @Override
    public TodoResponseDto updateTodo(Long id, UpdateTodoRequest todo) throws Exception {
        Todo existing = repo.findById(id).orElseThrow(() -> new Exception("Todo not found with id: " + id));
        existing.setTitle(todo.title());
        existing.setDescription(todo.description());
        existing.setCompleted(todo.completed());
        return mapToDto(repo.save(existing));
    }

    @Override
    public void deleteTodo(Long id) {
        Optional<Todo> todo = repo.findById(id);
        if(!todo.isEmpty()){
            repo.delete(todo.get());
        }
    }

    @Override
    public List<TodoResponseDto> getAllTodos() {
        return repo.findAll().stream().map(this::mapToDto).toList();
    }

    @Override
    public TodoResponseDto markCompleted(Long id) {
        Todo todo = repo.findById(id).orElseThrow(()->new RuntimeException("Todo not found with id: "+id));
        todo.setCompleted(!todo.getCompleted());
        return mapToDto(repo.save(todo));
    }
    private TodoResponseDto mapToDto(Todo todo){
        return new TodoResponseDto(todo.getId(), todo.getTitle(), todo.getDescription(), todo.getCompleted());
    }
}
