package com.example.demo.repository;

import com.example.demo.model.speaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface speakerRepository extends JpaRepository<speaker, Long> {
}
