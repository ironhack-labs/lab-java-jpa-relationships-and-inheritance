package com.ironhack.repository;

import com.ironhack.entity.InternalTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InternalTaskRepository extends JpaRepository<InternalTask, UUID> {}
