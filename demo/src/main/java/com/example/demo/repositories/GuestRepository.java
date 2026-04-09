package com.example.demo.repositories;

import com.example.demo.entities.Guest;
import com.example.demo.enums.Guest_status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<Guest,Long> {
    List<Guest> findByStatus(Guest_status status);
}
