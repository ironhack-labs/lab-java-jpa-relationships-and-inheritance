package org.example.relationshipsAndInheritance.EventManagement.repository;

import org.example.relationshipsAndInheritance.EventManagement.model.Guest;
import org.example.relationshipsAndInheritance.EventManagement.model.Status;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {

    List<Guest> findAllByStatus(Status status);
    List<Guest> findAllByName_FirstNameIgnoreCase(String firstName);

}
