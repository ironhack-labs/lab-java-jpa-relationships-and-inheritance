package com.ironhack.lab.repository.event;

import com.ironhack.lab.model.event.Guest;
import com.ironhack.lab.model.event.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
    // Query method: Find guests by status
    List<Guest> findByStatus(GuestStatus status);
}

