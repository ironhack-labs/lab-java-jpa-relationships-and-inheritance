package com.ironhack.lab.repository.nurse;

import com.ironhack.lab.model.nurse.Association;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssociationRepository extends JpaRepository<Association, Long> {
}

