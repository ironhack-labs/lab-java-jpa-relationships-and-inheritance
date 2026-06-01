package com.ironhack.lab.repository;

import com.ironhack.lab.model.nurse.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Integer> {
}
