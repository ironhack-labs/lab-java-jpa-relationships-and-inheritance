package com.ironhack.repository;

import com.ironhack.entity.BillableTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BillableTaskRepository extends JpaRepository<BillableTask, UUID> {}
