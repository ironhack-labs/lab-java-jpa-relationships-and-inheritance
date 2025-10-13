package com.ironhack.taskmanagementsystem.repository;


import com.ironhack.taskmanagementsystem.model.BillableTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillableTaskRepository extends JpaRepository<BillableTask, Long>{

}