package com.ironhack.lab.repository;

import com.ironhack.lab.model.event.Guest;
import com.ironhack.lab.model.event.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Integer> {

    List<Guest> findByStatus(GuestStatus status);
}
