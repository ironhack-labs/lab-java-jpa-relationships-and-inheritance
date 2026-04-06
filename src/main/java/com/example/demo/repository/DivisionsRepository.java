package com.example.demo.repository;

import com.example.demo.model.Division;
import com.example.demo.model.Guest;
import com.example.demo.model.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DivisionsRepository extends JpaRepository<Division,Long> {
    List<Division>findByDistrict(String street);
    List<Guest>findByGuestStatus(GuestStatus guestStatus);
}
