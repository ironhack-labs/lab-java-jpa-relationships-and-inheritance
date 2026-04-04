package com.relle.demo.Module_2.Interfaces;

import com.relle.demo.Module_2.Division; // Import your entity
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DivisionRepository extends JpaRepository<Division, Long> {
}