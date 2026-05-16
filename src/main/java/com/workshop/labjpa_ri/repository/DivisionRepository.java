package com.workshop.labjpa_ri.repository;

import com.workshop.labjpa_ri.model.Division;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DivisionRepository extends JpaRepository<Division, Long> {
}
