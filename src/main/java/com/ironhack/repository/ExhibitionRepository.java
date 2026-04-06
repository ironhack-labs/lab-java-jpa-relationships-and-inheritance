package com.ironhack.repository;

import com.ironhack.entity.Exhibition;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ExhibitionRepository extends JpaRepository<Exhibition, UUID> {}
