package com.ironhack.lab.repository;

import com.ironhack.lab.model.task.BillableTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillableTaskRepository extends JpaRepository<BillableTask, Integer> {
}
