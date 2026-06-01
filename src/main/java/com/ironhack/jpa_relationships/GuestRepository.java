package com.ironhack.jpa_relationships;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Integer> {

    List<Guest> findByStatus(GuestStatus status);
}