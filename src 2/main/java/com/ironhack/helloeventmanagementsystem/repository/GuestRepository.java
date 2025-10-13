package com.ironhack.helloeventmanagementsystem.repository;

import com.ironhack.helloeventmanagementsystem.enums.GuestStatus;
import com.ironhack.helloeventmanagementsystem.model.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findGuestsByStatus(GuestStatus status);
}