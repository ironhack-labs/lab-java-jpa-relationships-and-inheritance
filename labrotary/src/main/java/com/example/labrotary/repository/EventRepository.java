package com.example.labrotary.repository;

import com.example.labrotary.entity.event.BaseEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<BaseEvent, Long> { }