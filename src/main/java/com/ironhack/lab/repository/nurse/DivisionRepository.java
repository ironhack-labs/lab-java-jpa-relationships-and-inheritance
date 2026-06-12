package com.ironhack.lab.repository.nurse;

import com.ironhack.lab.model.nurse.Division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DivisionRepository extends JpaRepository<Division, Long> {
    // Query method: Find divisions by district
    List<Division> findByDistrict(String district);
}

