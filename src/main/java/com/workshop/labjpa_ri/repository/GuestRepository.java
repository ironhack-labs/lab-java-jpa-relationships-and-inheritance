package com.workshop.labjpa_ri.repository;

import com.workshop.labjpa_ri.model.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}