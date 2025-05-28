package org.example.relationshipsAndInheritance.NurseAssociation.repository;


import org.example.relationshipsAndInheritance.NurseAssociation.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

}
