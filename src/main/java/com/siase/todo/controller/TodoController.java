package com.siase.todo.controller;

import com.siase.todo.entity.Todo;
import com.siase.todo.service.ITodoService;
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
    public ResponseEntity<List<Todo>> getAll() {
        return ResponseEntity.ok(service.getAllTodos());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Todo>getById(@PathVariable @Positive Long id){
        return ResponseEntity.ok(service.getById(id));
    }
    @PostMapping
    public ResponseEntity<Todo>create(@RequestBody Todo todo){
        Todo newTodo = service.createTodo(todo);
        return new ResponseEntity<>(newTodo, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Todo>update(@PathVariable Long id,@RequestBody Todo todo) throws Exception {
        Todo newTodo = service.updateTodo(id,todo);
        return ResponseEntity.ok(newTodo);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Todo>delete(@PathVariable Long id){
        service.deleteTodo(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Todo>markCompleted(@PathVariable Long id)  {
        Todo newTodo = service.markCompleted(id);
        return new ResponseEntity<>(newTodo, HttpStatus.OK);
    }
}
