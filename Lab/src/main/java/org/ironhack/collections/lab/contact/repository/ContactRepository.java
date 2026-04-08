package org.ironhack.collections.lab.contact.repository;

import org.ironhack.collections.lab.contact.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
