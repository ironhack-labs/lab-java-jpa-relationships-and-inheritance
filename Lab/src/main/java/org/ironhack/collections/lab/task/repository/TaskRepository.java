package org.ironhack.collections.lab.task.repository;

import org.ironhack.collections.lab.task.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}