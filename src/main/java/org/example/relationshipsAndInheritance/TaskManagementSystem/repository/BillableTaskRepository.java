package org.example.relationshipsAndInheritance.TaskManagementSystem.repository;


import org.example.relationshipsAndInheritance.TaskManagementSystem.model.BillableTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillableTaskRepository extends JpaRepository<BillableTask, Long> {


}
