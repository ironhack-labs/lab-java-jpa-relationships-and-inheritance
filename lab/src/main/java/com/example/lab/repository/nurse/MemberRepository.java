package com.example.lab.repository.nurse;

import com.example.lab.model.nurse.Member;
import com.example.lab.model.nurse.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    List<Member> findByStatus(Status status);
}
