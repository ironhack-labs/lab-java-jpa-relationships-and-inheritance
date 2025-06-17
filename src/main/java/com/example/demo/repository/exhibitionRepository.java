package com.example.demo.repository;

import com.example.demo.model.exhibition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface exhibitionRepository extends JpaRepository<exhibition, Integer> {
}
