package org.example.relationshipsAndInheritance.config;


import org.example.relationshipsAndInheritance.NurseAssociation.model.Association;
import org.example.relationshipsAndInheritance.NurseAssociation.model.Division;
import org.example.relationshipsAndInheritance.NurseAssociation.model.Member;
import org.example.relationshipsAndInheritance.NurseAssociation.model.Status;
import org.example.relationshipsAndInheritance.NurseAssociation.repository.AssociationRepository;
import org.example.relationshipsAndInheritance.NurseAssociation.repository.DivisionRepository;
import org.example.relationshipsAndInheritance.NurseAssociation.repository.MemberRepository;
import org.example.relationshipsAndInheritance.PublicRelationsContactSystem.model.Name;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Configuration

public class AssociationDataLoader implements CommandLineRunner {


    private final MemberRepository memberRepository;
    private final DivisionRepository divisionRepository;
    private final AssociationRepository associationRepository;
    private final DivisionRepository division;

    public AssociationDataLoader(MemberRepository memberRepository, DivisionRepository divisionRepository, AssociationRepository associationRepository, DivisionRepository division) {
        this.memberRepository = memberRepository;
        this.divisionRepository = divisionRepository;
        this.associationRepository = associationRepository;
        this.division = division;
    }


    @Override
    public void run(String... args) throws Exception {

        Association association = new Association();
        association.setName("Association");

        List<Division> divisions = new ArrayList<>();

        for (int i = 1; i <= 7; i++) {
            Division division = new Division();
            division.setName("Division " + i);
            division.setDistrict("District " + i);
            division.setPresident("President " + i);
            division.setAssociation(association); // link to parent


            Member member = new Member();

            Name name = new Name();
            name.setFirstName("John");
            name.setLastName("Doe " + i);

            member.setName(name);
            member.setStatus(Status.ACTIVE);
            member.setRenewalDate(LocalDate.now().plusYears(1));
            member.setDivision(division);

            List<Member> members = new ArrayList<>();
            members.add(member);
            division.setMembers(members);

            divisions.add(division);
        }

        association.setDivisions(divisions);


        associationRepository.save(association);
    }
}





