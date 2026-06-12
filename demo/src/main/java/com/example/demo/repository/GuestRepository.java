package com.example.lab.repository;

import com.example.lab.model.event.Guest;
import com.example.lab.model.event.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findByStatus(GuestStatus status); // Custom required query
}