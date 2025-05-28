package org.example.relationshipsAndInheritance.EventManagement.repository;

import org.example.relationshipsAndInheritance.EventManagement.model.Exhibition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExhibitionRepository extends JpaRepository<Exhibition, Long> {
}
