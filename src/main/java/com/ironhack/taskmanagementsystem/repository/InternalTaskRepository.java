package com.ironhack.taskmanagementsystem.repository;

import com.ironhack.taskmanagementsystem.model.InternalTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InternalTaskRepository extends JpaRepository<InternalTask, Long>{

}