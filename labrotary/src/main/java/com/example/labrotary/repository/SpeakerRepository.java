package com.example.labrotary.repository;

import com.example.labrotary.entity.event.Speaker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeakerRepository extends JpaRepository<Speaker, Long> { }