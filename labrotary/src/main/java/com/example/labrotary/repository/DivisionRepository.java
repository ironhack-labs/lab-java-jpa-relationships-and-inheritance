package com.example.labrotary.repository;

import com.example.labrotary.entity.nurse.Division;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DivisionRepository extends JpaRepository<Division, Long> {
    List<Division> findByDistrict(String district);   // Bonus query
}