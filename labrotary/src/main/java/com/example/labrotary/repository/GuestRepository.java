package com.example.labrotary.repository;

import com.example.labrotary.entity.event.Guest;
import com.example.labrotary.entity.event.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findByStatus(GuestStatus status);   // Bonus query
}