package com.relle.demo.Module_2.Interfaces;

import com.relle.demo.Module_2.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

}
