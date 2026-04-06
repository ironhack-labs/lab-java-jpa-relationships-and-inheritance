package com.ironhack.repository;

import com.ironhack.entity.Guest;
import com.ironhack.model.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface GuestRepository extends JpaRepository<Guest, UUID> {
    List<Guest> findByStatus(GuestStatus status);
}
