package com.example.mainapp;

import com.example.nursemodule.Entity.*;
import com.example.nursemodule.Enum.MemberStatus;
import com.example.nursemodule.Repository.AssociationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(AssociationRepository associationRepository) {
        return args -> {
            Association association = new Association();
            association.setName("Nurse Association of Spain");

            for (int i = 1; i <= 7; i++) {
                Division division = new Division();
                division.setName("Division " + i);
                division.setDistrict("District " + i);
                division.setAssociation(association);

                Member member = new Member();
                member.setName("Member " + i);
                member.setStatus(MemberStatus.ACTIVE);
                member.setRenewalDate(LocalDate.now().plusYears(1));
                member.setDivision(division);

                division.setPresident(member);
                division.getMembers().add(member);

                association.getDivisions().add(division);
            }

            associationRepository.save(association);
            System.out.println("Data Successfully Seeded in Multi-Module System!");
        };
    }
}