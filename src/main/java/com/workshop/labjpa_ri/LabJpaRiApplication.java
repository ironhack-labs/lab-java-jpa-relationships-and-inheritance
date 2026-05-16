package com.workshop.labjpa_ri;

import com.workshop.labjpa_ri.model.*;
import com.workshop.labjpa_ri.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LabJpaRiApplication {

    public static void main(String[] args) {
        SpringApplication.run(LabJpaRiApplication.class, args);
    }

    @Bean
    CommandLineRunner run(
            ContactRepository contactRepository,
            AssociationRepository associationRepository,
            ConferenceRepository conferenceRepository
    ) {

        return args -> {

            Name name = new Name(
                    "Dr.",
                    "Maria",
                    "Elena",
                    "Lopez"
            );

            Contact contact = new Contact(
                    "PR Solutions",
                    "Manager",
                    name
            );

            contactRepository.save(contact);

            Member president = new Member(
                    "Carlos Ruiz",
                    MemberStatus.ACTIVE,
                    LocalDate.now()
            );

            Member member1 = new Member(
                    "Ana Torres",
                    MemberStatus.ACTIVE,
                    LocalDate.now()
            );

            Division division1 = new Division(
                    "Emergency Division",
                    "Madrid",
                    president,
                    List.of(member1)
            );

            Association association = new Association(
                    "Nurse Association of Spain",
                    List.of(division1)
            );

            associationRepository.save(association);

            Guest guest1 = new Guest(
                    "Laura",
                    GuestStatus.ATTENDING
            );

            Speaker speaker1 = new Speaker(
                    "Dr. Smith",
                    45
            );

            Conference conference = new Conference(
                    "Tech Conference",
                    LocalDate.now(),
                    120,
                    "Barcelona",
                    List.of(guest1),
                    List.of(speaker1)
            );

            conferenceRepository.save(conference);
        };
    }
}