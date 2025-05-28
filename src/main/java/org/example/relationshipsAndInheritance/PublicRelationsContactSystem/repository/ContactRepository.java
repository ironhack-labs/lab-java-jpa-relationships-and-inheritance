package org.example.relationshipsAndInheritance.PublicRelationsContactSystem.repository;


import org.example.relationshipsAndInheritance.PublicRelationsContactSystem.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
}
