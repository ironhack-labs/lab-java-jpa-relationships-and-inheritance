package com.example.labrotary.repository;

import com.example.labrotary.entity.nurse.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> { }