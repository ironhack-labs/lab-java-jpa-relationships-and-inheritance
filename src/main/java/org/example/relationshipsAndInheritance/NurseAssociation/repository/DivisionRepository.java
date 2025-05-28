package org.example.relationshipsAndInheritance.NurseAssociation.repository;


import org.example.relationshipsAndInheritance.NurseAssociation.model.Division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DivisionRepository extends JpaRepository<Division, Long> {

    @Query
    List<Division> findAllByDistrict(String district);
}
