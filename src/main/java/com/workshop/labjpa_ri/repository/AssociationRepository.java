package com.workshop.labjpa_ri.repository;

import com.workshop.labjpa_ri.model.Association;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssociationRepository extends JpaRepository<Association, Long> {
}