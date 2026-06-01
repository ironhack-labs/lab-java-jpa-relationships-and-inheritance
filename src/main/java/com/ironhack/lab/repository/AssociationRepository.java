package com.ironhack.lab.repository;

import com.ironhack.lab.model.nurse.Association;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssociationRepository extends JpaRepository<Association, Integer> {
}
