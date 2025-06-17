package com.example.demo.repository;

import com.example.demo.model.contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface contactRepository extends JpaRepository<contact, Long> {

}
