package org.ironhack.collections.lab.event.repository;

import org.ironhack.collections.lab.event.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findByStatus(Enum status);
}
