package com.ironhack.helloeventmanagementsystem.repository;

import com.ironhack.helloeventmanagementsystem.model.Conference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConferenceRepository extends JpaRepository<Conference, Long> {}