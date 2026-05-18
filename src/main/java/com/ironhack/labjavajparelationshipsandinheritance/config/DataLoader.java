package com.ironhack.labjavajparelationshipsandinheritance.config;

import com.ironhack.labjavajparelationshipsandinheritance.model.association.Association;
import com.ironhack.labjavajparelationshipsandinheritance.model.contact.Contact;
import com.ironhack.labjavajparelationshipsandinheritance.model.contact.Name;
import com.ironhack.labjavajparelationshipsandinheritance.model.event.*;
import com.ironhack.labjavajparelationshipsandinheritance.repository.*;
import com.ironhack.labjavajparelationshipsandinheritance.model.association.Division;
import org.springframework.boot.CommandLineRunner;
import com.ironhack.labjavajparelationshipsandinheritance.model.association.Member;
import com.ironhack.labjavajparelationshipsandinheritance.model.association.MemberStatus;

import java.util.Arrays;

import java.time.LocalDate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner run(
            ContactRepository contactRepository,
            AssociationRepository associationRepository,
            DivisionRepository divisionRepository,
            MemberRepository memberRepository,
            EventRepository eventRepository,
            ConferenceRepository conferenceRepository,
            ExhibitionRepository exhibitionRepository,
            GuestRepository guestRepository,
            SpeakerRepository speakerRepository
    ) {

        return args -> {
            Name name1 = new Name(
                    "Mr.",
                    "John",
                    "Doe",
                    "Johnny");

            Contact contact1 = new Contact();
            contact1.setCompany("Google");
            contact1.setTitle("Manager");
            contact1.setName(name1);
            contactRepository.save(contact1);

//Creando la asociacion
            Association association1 = new Association();
            association1.setName("Association Cubli");
            associationRepository.save(association1);

//Creando las divisiones
            Division division1 = new Division();
            division1.setName("Division 1");
            division1.setDistrict("District 1");
            division1.setAssociation(association1);
            divisionRepository.save(division1);

            //Creando miembro
            Member member1 =new Member();
            member1.setName("Marcos");
            member1.setStatus(MemberStatus.ACTIVE);
            member1.setRenewalDate(LocalDate.of(2026, 12, 22));
            member1.setDivision(division1);
            memberRepository.save(member1);

            //El Presi
            division1.setPresident(member1);
            divisionRepository.save(division1);

            Division division2 = new Division();
            division2.setName("Division 2");
            division2.setDistrict("District 2");
            division2.setAssociation(association1);
            divisionRepository.save(division2);

            Member member2 =new Member();
            member2.setName("Maria");
            member2.setStatus(MemberStatus.ACTIVE);
            member2.setRenewalDate(LocalDate.of(2026, 5, 12));
            member2.setDivision(division2);
            memberRepository.save(member2);

            division2.setPresident(member2);
            divisionRepository.save(division2);

            //division3
            Division division3 = new Division();
            division3.setName("Division 3");
            division3.setDistrict("District 3");
            division3.setAssociation(association1);
            divisionRepository.save(division3);

            Member member3 =new Member();
            member3.setName("Juan");
            member3.setStatus(MemberStatus.ACTIVE);
            member3.setRenewalDate(LocalDate.of(2026, 1, 12));
            member3.setDivision(division3);
            memberRepository.save(member3);

            division3.setPresident(member3);
            divisionRepository.save(division3);

            //division4
            Division division4 = new Division();
            division4.setName("Division 4");
            division4.setDistrict("District 4");
            division4.setAssociation(association1);
            divisionRepository.save(division4);

            Member member4 =new Member();
            member4.setName("Pedro");
            member4.setStatus(MemberStatus.ACTIVE);
            member4.setRenewalDate(LocalDate.of(2026, 1, 12));
            member4.setDivision(division4);
            memberRepository.save(member4);

            division4.setPresident(member4);
            divisionRepository.save(division4);

            //division5
            Division division5 = new Division();
            division5.setName("Division 5");
            division5.setDistrict("District 5");
            division5.setAssociation(association1);
            divisionRepository.save(division5);

            Member member5 =new Member();
            member5.setName("Jose");
            member5.setStatus(MemberStatus.ACTIVE);
            member5.setRenewalDate(LocalDate.of(2026, 1, 12));
            member5.setDivision(division5);
            memberRepository.save(member5);

            division5.setPresident(member5);
            divisionRepository.save(division5);

            //division6
            Division division6 = new Division();
            division6.setName("Division 6");
            division6.setDistrict("District 6");
            division6.setAssociation(association1);
            divisionRepository.save(division6);

            Member member6 =new Member();
            member6.setName("Hector");
            member6.setStatus(MemberStatus.ACTIVE);
            member6.setRenewalDate(LocalDate.of(2026, 1, 12));
            member6.setDivision(division6);
            memberRepository.save(member6);

            division6.setPresident(member6);
            divisionRepository.save(division6);

            //Division 7
            Division division7 = new Division();
            division7.setName("Division 7");
            division7.setDistrict("District 7");
            division7.setAssociation(association1);
            divisionRepository.save(division7);

            Member member7 =new Member();
            member7.setName("Maria");
            member7.setStatus(MemberStatus.ACTIVE);
            member7.setRenewalDate(LocalDate.of(2026, 1, 12));
            member7.setDivision(division7);
            memberRepository.save(member7);

            division7.setPresident(member7);
            divisionRepository.save(division7);

            //Creando invitados
            Guest guest1 = new Guest();
            guest1.setName("Marc Brocoli");
            guest1.setStatus(GuestStatus.ATTENDING);
            guestRepository.save(guest1);

            Guest guest2 = new Guest();
            guest2.setName("Maria Kano");
            guest2.setStatus(GuestStatus.NOT_RESPONSE);
            guestRepository.save(guest2);

            Guest guest3 = new Guest();
            guest3.setName("Juan Perez");
            guest3.setStatus(GuestStatus.NOT_ATTENDING);
            guestRepository.save(guest3);

            //speakers
            Speaker speaker1 = new Speaker();
            speaker1.setName("Pepe Rubianes");
            speaker1.setPresentationDuration(80);
            speakerRepository.save(speaker1);

            Speaker speaker2 = new Speaker();
            speaker2.setName("Juan Perez");
            speaker2.setPresentationDuration(100);
            speakerRepository.save(speaker2);

            Speaker speaker3 = new Speaker();
            speaker3.setName("Maria Kano");
            speaker3.setPresentationDuration(120);
            speakerRepository.save(speaker3);

            //conferencias
            Conference conference1 = new Conference();
            conference1.setTitle("Más baratas las patatas");
            conference1.setDate(LocalDate.of(2026, 1, 12));
            conference1.setDuration(120);
            conference1.setLocation("Barcelona");
            conference1.setGuests(Arrays.asList(guest1, guest2, guest3));
            conference1.setSpeakers(Arrays.asList(speaker1, speaker2, speaker3));
            conferenceRepository.save(conference1);

            //exhibitions
            Exhibition exhibition1 = new Exhibition();
            exhibition1.setTitle("Avada Kedavra");
            exhibition1.setDate(LocalDate.of (2026, 4, 12));
            exhibition1.setDuration(180);
            exhibition1.setLocation("Piantón");

            exhibition1.setGuests(Arrays.asList(guest1, guest2, guest3));
            exhibitionRepository.save(exhibition1);
        };
    }
}
