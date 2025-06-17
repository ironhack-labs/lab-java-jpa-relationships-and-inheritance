package com.example.demo.repository;

import com.example.demo.model.event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface eventRepository extends JpaRepository<event, Long> {
}
