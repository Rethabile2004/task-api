package com.siase.task.repository;

import com.siase.task.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project,Long> {
    Optional<Project> findByIdAndOwnerId(Long id, Long ownerId);
    Page<Project> findByOwnerId(Long id, Pageable pageable);
//    Page<Proje>
}
