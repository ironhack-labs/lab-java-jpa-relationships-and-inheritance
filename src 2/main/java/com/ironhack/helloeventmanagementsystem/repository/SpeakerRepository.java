package com.ironhack.helloeventmanagementsystem.repository;

import com.ironhack.helloeventmanagementsystem.model.Speaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpeakerRepository extends JpaRepository<Speaker, Long> {}