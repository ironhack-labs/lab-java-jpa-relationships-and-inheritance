package com.example.demo.repository;

import com.example.demo.model.association;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface associationRepository extends JpaRepository<association, Long> {
}
