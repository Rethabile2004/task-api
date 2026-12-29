package com.siase.todo.service.impl;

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
    public Todo getById(Long id) {
        Optional<Todo> todo = repo.findById(id);
        if (todo.isEmpty()) {
            return null;
        }
        return todo.get();
    }

    @Override
    public Todo createTodo(Todo todo) {
        todo.setId(null);
        return repo.save(todo);
    }

    @Override
    public Todo updateTodo(Long id, Todo todo) throws Exception {
        Todo existing = repo.findById(id).orElseThrow(() -> new Exception("Todo not found with id: " + id));
        existing.setTitle(todo.getTitle());
        existing.setDescription(todo.getDescription());
        existing.setCompleted(todo.getCompleted());
        return repo.save(existing);
    }

    @Override
    public void deleteTodo(Long id) {
        Optional<Todo> todo = repo.findById(id);
        if(!todo.isEmpty()){
            repo.delete(todo.get());
        }
    }

    @Override
    public List<Todo> getAllTodos() {
        return repo.findAll();
    }

    @Override
    public Todo markCompleted(Long id) {
        Todo todo = repo.findById(id).orElseThrow(()->new RuntimeException("Todo not found with id: "+id));
        todo.setCompleted(!todo.getCompleted());
        return repo.save(todo);
    }
}
