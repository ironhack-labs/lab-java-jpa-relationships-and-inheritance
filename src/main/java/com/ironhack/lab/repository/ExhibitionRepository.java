package com.ironhack.lab.repository;

import com.ironhack.lab.model.event.Exhibition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExhibitionRepository extends JpaRepository<Exhibition, Integer> {
}
