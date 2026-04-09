package com.example.labrotary.repository;

import com.example.labrotary.entity.pr.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}