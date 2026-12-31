package com.siase.task.repository;

import com.siase.task.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task,Long> {
    Page<Task> findByOwnerIdAndCompleted(Long userId, boolean completed, Pageable pageable);
    Optional<Task> findByIdAndOwnerId(Long id, Long ownerId);
    Page<Task> findByOwnerId(Long id, Pageable pageable);
    void deleteByProjectId(Long id);
    Page<Task> findByProjectId(Long projectId, Pageable pageable);
    Page<Task> findByProjectIdAndCompleted(Long projectId, boolean completed, Pageable pageable);
}
