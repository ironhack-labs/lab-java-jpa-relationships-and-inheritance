package com.ironhack.lab.repository;

import com.ironhack.lab.model.nurse.Division;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DivisionRepository extends JpaRepository<Division, Integer> {

    List<Division> findByDistrict(String district);
}
