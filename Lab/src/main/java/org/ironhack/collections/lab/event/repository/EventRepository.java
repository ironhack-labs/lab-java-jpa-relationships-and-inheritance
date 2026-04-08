package org.ironhack.collections.lab.event.repository;

import org.ironhack.collections.lab.event.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
