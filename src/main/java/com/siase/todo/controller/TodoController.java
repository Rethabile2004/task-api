package com.siase.todo.controller;

import com.siase.todo.dtos.CreateTodoRequest;
import com.siase.todo.dtos.TodoResponseDto;
import com.siase.todo.dtos.UpdateTodoRequest;
import com.siase.todo.service.ITodoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/todos")
public class TodoController {
    private final ITodoService service;

    @GetMapping
    public ResponseEntity<List<TodoResponseDto>> getAll() {
        return ResponseEntity.ok(service.getAllTodos());
    }
    @GetMapping("/{id}")
    public ResponseEntity<TodoResponseDto>getById(@PathVariable @Positive Long id){
        return ResponseEntity.ok(service.getById(id));
    }
    @PostMapping
    public ResponseEntity<TodoResponseDto>create(@Valid @RequestBody CreateTodoRequest todo){
        TodoResponseDto newTodo = service.createTodo(todo);
        return new ResponseEntity<>(newTodo, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<TodoResponseDto>update(@PathVariable Long id,@Valid @RequestBody UpdateTodoRequest todo) throws Exception {
        TodoResponseDto newTodo = service.updateTodo(id,todo);
        return ResponseEntity.ok(newTodo);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<TodoResponseDto>delete(@PathVariable @Positive Long id){
        service.deleteTodo(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<TodoResponseDto>markCompleted(@PathVariable @Positive Long id)  {
        TodoResponseDto newTodo = service.markCompleted(id);
        return new ResponseEntity<>(newTodo, HttpStatus.OK);
    }
}
