package com.example.demo.repository;

import com.example.demo.model.conference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface conferenceRepository extends JpaRepository<conference, Long> {
}
