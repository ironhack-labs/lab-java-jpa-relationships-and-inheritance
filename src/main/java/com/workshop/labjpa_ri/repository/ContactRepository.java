package com.workshop.labjpa_ri.repository;

import com.workshop.labjpa_ri.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}