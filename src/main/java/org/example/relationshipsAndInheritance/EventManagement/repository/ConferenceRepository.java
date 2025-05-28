package org.example.relationshipsAndInheritance.EventManagement.repository;

import org.example.relationshipsAndInheritance.EventManagement.model.Conference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConferenceRepository extends JpaRepository<Conference, Long> {
}
