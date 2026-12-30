package com.siase.todo.repository;

import com.siase.todo.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TodoRepository extends JpaRepository<Todo,Long> {
    Page<Todo> findByOwnerIdAndCompleted(Long userId,boolean completed, Pageable pageable);
    Optional<Todo> findByIdAndOwnerId(Long id,Long ownerId);
    Page<Todo> findByOwnerId(Long id,Pageable pageable);
}
