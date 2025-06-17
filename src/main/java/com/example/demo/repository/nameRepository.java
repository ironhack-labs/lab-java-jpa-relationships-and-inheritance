package com.example.demo.repository;

import com.example.demo.model.name;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface nameRepository extends JpaRepository<name, Long> {
}
