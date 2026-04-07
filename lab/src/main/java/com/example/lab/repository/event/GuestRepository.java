package com.example.lab.repository.event;

import com.example.lab.model.event.Guest;
import com.example.lab.model.event.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    List<Guest> findByStatus(GuestStatus status);
}
