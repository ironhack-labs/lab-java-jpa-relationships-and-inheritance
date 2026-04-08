package org.ironhack.collections.lab.association.repository;

import org.ironhack.collections.lab.association.entity.Association;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssociationRepository extends JpaRepository<Association, Long> {
}
