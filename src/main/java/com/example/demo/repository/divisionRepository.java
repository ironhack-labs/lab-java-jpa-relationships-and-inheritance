package com.example.demo.repository;

import com.example.demo.model.division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface divisionRepository extends JpaRepository<division, Long> {
}
