package com.example.lab.config;

import com.example.lab.model.event.*;
import com.example.lab.model.nurse.Association;
import com.example.lab.model.nurse.Division;
import com.example.lab.model.nurse.Member;
import com.example.lab.model.nurse.Status;
import com.example.lab.model.pr.Contact;
import com.example.lab.model.pr.Name;
import com.example.lab.model.task.BillableTask;
import com.example.lab.model.task.InternalTask;
import com.example.lab.repository.event.EventRepository;
import com.example.lab.repository.nurse.AssociationRepository;
import com.example.lab.repository.pr.ContactRepository;
import com.example.lab.repository.task.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(
            ContactRepository contactRepo,
            AssociationRepository associationRepo,
            EventRepository eventRepo,
            TaskRepository taskRepo
    ) {
        return args -> {

            // 1. CONTACT
            Contact c1 = new Contact();
            c1.setCompany("Google");
            c1.setTitle("Manager");
            c1.setName(new Name("Mr.", "Ali", "A.", "Aliyev"));

            Contact c2 = new Contact();
            c2.setCompany("Amazon");
            c2.setTitle("Engineer");
            c2.setName(new Name("Ms.", "Leyla", "B.", "Mammadova"));

            Contact c3 = new Contact();
            c3.setCompany("Microsoft");
            c3.setTitle("Director");
            c3.setName(new Name("Dr.", "Kamran", "C.", "Huseynov"));

            contactRepo.saveAll(List.of(c1, c2, c3));


            // 2. NURSE SYSTEM
            Association association = new Association();
            association.setName("Nurse Association");

            List<Division> divisions = new ArrayList<>();

            for (int i = 1; i <= 3; i++) {

                Division division = new Division();
                division.setName("Division " + i);
                division.setDistrict("District " + i);
                division.setAssociation(association);

                Member member = new Member();
                member.setName("Member " + i);
                member.setStatus(Status.ACTIVE);
                member.setRenewalDate(LocalDate.now());
                member.setDivision(division);

                division.setMembers(List.of(member));
                division.setPresident(member);

                divisions.add(division);
            }

            association.setDivisions(divisions);
            associationRepo.save(association);


            // 3. EVENT SYSTEM

            Guest g1 = new Guest();
            g1.setName("Guest 1");
            g1.setStatus(GuestStatus.ATTENDING);

            Guest g2 = new Guest();
            g2.setName("Guest 2");
            g2.setStatus(GuestStatus.NO_RESPONSE);

            Guest g3 = new Guest();
            g3.setName("Guest 3");
            g3.setStatus(GuestStatus.NOT_ATTENDING);

            Conference conf = new Conference();
            conf.setTitle("Tech Conference");
            conf.setDate(LocalDate.now());
            conf.setDuration(3);
            conf.setLocation("Baku");
            conf.setGuests(List.of(g1, g2));

            Speaker s1 = new Speaker();
            s1.setName("Speaker 1");
            s1.setPresentationDuration(60);

            Speaker s2 = new Speaker();
            s2.setName("Speaker 2");
            s2.setPresentationDuration(45);

            conf.setSpeakers(List.of(s1, s2));

            Exhibition ex1 = new Exhibition();
            ex1.setTitle("Art Expo");
            ex1.setDate(LocalDate.now().plusDays(5));
            ex1.setDuration(2);
            ex1.setLocation("Baku");
            ex1.setGuests(List.of(g2, g3));

            Exhibition ex2 = new Exhibition();
            ex2.setTitle("Science Expo");
            ex2.setDate(LocalDate.now().plusDays(10));
            ex2.setDuration(1);
            ex2.setLocation("Baku");
            ex2.setGuests(List.of(g1));

            eventRepo.saveAll(List.of(conf, ex1, ex2));


            // 4. TASK SYSTEM

            BillableTask t1 = new BillableTask();
            t1.setTitle("Client Project");
            t1.setDueDate(LocalDate.now().plusDays(2));
            t1.setCompleted(false);
            t1.setHourlyRate(new BigDecimal("50"));

            InternalTask t2 = new InternalTask();
            t2.setTitle("Team Meeting");
            t2.setDueDate(LocalDate.now().plusDays(1));
            t2.setCompleted(false);

            BillableTask t3 = new BillableTask();
            t3.setTitle("Consulting");
            t3.setDueDate(LocalDate.now().plusDays(5));
            t3.setCompleted(true);
            t3.setHourlyRate(new BigDecimal("70"));

            taskRepo.saveAll(List.of(t1, t2, t3));
        };
    }
}