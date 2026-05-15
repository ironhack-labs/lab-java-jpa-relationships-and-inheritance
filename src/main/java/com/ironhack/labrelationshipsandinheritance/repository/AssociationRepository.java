package com.ironhack.labrelationshipsandinheritance.repository;

import com.ironhack.labrelationshipsandinheritance.model.Association;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssociationRepository extends JpaRepository<Association, Long> {
}
