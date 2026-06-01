package com.ironhack.lab.repository;

import com.ironhack.lab.model.task.InternalTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternalTaskRepository extends JpaRepository<InternalTask, Integer> {
}
