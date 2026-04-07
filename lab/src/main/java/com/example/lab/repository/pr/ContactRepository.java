package com.example.lab.repository.pr;

import com.example.lab.model.pr.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
