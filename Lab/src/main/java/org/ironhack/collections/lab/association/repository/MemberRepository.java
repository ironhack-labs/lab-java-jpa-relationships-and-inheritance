package org.ironhack.collections.lab.association.repository;

import org.ironhack.collections.lab.association.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
