package org.example.relationshipsAndInheritance.EventManagement.repository;


import org.example.relationshipsAndInheritance.EventManagement.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
}
