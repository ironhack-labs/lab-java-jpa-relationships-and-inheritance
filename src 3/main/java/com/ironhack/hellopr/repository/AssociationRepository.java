package com.ironhack.hellopr.repository;

import com.ironhack.hellopr.model.Association;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssociationRepository extends JpaRepository<Association, Long>{}