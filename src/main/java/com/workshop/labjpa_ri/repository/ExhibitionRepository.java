package com.workshop.labjpa_ri.repository;

import com.workshop.labjpa_ri.model.Exhibition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExhibitionRepository extends JpaRepository<Exhibition, Long> {
}