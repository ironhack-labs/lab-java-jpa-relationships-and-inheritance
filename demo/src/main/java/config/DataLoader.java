package config;

import com.example.lab.model.event.*;
import com.example.lab.model.nurse.*;
import com.example.lab.model.pr.*;
import com.example.lab.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ContactRepository contactRepository;
    private final AssociationRepository associationRepository;
    private final EventRepository eventRepository;

    public DataLoader(ContactRepository contactRepository,
                      AssociationRepository associationRepository,
                      EventRepository eventRepository) {
        this.contactRepository = contactRepository;
        this.associationRepository = associationRepository;
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Seed Module 1: PR Contacts
        contactRepository.saveAll(List.of(
                new Contact("TechCorp", "Director", new Name("Dr.", "Alan", "M.", "Turing")),
                new Contact("BioHealth", "Manager", new Name("Mrs.", "Jane", "R.", "Doe")),
                new Contact("EduGlobal", "Coordinator", new Name("Mr.", "John", "S.", "Smith"))
        ));

        // 2. Seed Module 2: Nurse Association (1 Association, 7 Divisions, each with members)
        Association association = new Association("Nurse Association of Spain");

        for (int i = 1; i <= 7; i++) {
            Member president = new Member("President " + i, MemberStatus.ACTIVE, LocalDate.now().plusYears(1));
            Division division = new Division("Division " + i, "District " + (i % 3 == 0 ? "North" : "South"), president);

            // Add an extra standard member to each division
            Member basicMember = new Member("Member " + i, MemberStatus.LAPSED, LocalDate.now().minusMonths(2));
            division.addMember(basicMember);

            association.addDivision(division);
        }
        associationRepository.save(association);

        // 3. Seed Module 3: Event Management System
        Conference conference = new Conference("Global Health Summit", LocalDate.now().plusMonths(1), 3, "Madrid");
        Guest guest1 = new Guest("Alice Green", GuestStatus.ATTENDING);
        Guest guest2 = new Guest("Bob White", GuestStatus.NO_RESPONSE);
        Speaker speaker1 = new Speaker("Dr. Olivia Holt", 45);

        conference.getGuests().addAll(List.of(guest1, guest2));
        conference.getSpeakers().add(speaker1);

        Exhibition exhibition = new Exhibition("Medical Tech Expo", LocalDate.now().plusMonths(2), 2, "Barcelona");
        Guest guest3 = new Guest("Charlie Black", GuestStatus.NOT_ATTENDING);
        exhibition.getGuests().add(guest3);

        eventRepository.saveAll(List.of(conference, exhibition));

        System.out.println(">>> Demo data securely persisted into database via CommandLineRunner.");
    }
}