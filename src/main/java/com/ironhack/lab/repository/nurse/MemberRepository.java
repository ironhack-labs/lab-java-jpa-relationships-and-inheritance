package com.ironhack.lab.repository.nurse;

import com.ironhack.lab.model.nurse.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
}

