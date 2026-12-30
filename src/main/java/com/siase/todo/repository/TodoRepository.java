package com.siase.todo.repository;

import com.siase.todo.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo,Long> {
    Page<Todo> findByCompleted(boolean completed, Pageable pageable);
}
