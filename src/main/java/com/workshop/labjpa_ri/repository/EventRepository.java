package com.workshop.labjpa_ri.repository;

import com.workshop.labjpa_ri.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}