package com.workshop.labjpa_ri.repository;

import com.workshop.labjpa_ri.model.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRepository extends JpaRepository<Conference, Long> {
}