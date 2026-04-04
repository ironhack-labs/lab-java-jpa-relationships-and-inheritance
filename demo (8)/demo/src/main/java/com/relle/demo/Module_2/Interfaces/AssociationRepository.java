package com.relle.demo.Module_2.Interfaces;

import com.relle.demo.Module_2.Association; // Import your entity
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssociationRepository extends JpaRepository<Association, Long> {
}