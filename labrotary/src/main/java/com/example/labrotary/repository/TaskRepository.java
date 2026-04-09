package com.example.labrotary.repository;

import com.example.labrotary.entity.task.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // We can add polymorphic queries if needed
}