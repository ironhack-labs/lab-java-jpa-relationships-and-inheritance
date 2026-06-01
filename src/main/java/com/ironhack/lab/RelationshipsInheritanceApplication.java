package com.ironhack.lab;

import com.ironhack.lab.model.contact.Contact;
import com.ironhack.lab.model.contact.Name;
import com.ironhack.lab.model.event.Conference;
import com.ironhack.lab.model.event.Exhibition;
import com.ironhack.lab.model.event.Guest;
import com.ironhack.lab.model.event.GuestStatus;
import com.ironhack.lab.model.event.Speaker;
import com.ironhack.lab.model.nurse.Association;
import com.ironhack.lab.model.nurse.Division;
import com.ironhack.lab.model.nurse.Member;
import com.ironhack.lab.model.nurse.MemberStatus;
import com.ironhack.lab.model.task.BillableTask;
import com.ironhack.lab.model.task.InternalTask;
import com.ironhack.lab.repository.AssociationRepository;
import com.ironhack.lab.repository.ConferenceRepository;
import com.ironhack.lab.repository.ContactRepository;
import com.ironhack.lab.repository.DivisionRepository;
import com.ironhack.lab.repository.ExhibitionRepository;
import com.ironhack.lab.repository.GuestRepository;
import com.ironhack.lab.repository.SpeakerRepository;
import com.ironhack.lab.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class RelationshipsInheritanceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RelationshipsInheritanceApplication.class, args);
    }

    @Bean
    CommandLineRunner run(
            ContactRepository contactRepository,
            AssociationRepository associationRepository,
            DivisionRepository divisionRepository,
            ConferenceRepository conferenceRepository,
            ExhibitionRepository exhibitionRepository,
            GuestRepository guestRepository,
            SpeakerRepository speakerRepository,
            TaskRepository taskRepository) {
        return args -> {
            contactRepository.save(new Contact("Acme Corp", "CEO", new Name("Dr.", "Alice", "M.", "Morgan")));
            contactRepository.save(new Contact("Globex", "Marketing Director", new Name("Mr.", "Bruno", "J.", "Lopez")));
            contactRepository.save(new Contact("Initech", "Account Manager", new Name("Mrs.", "Carla", "A.", "Reyes")));

            Association association = new Association("Nurse Association of Spain");
            for (int i = 1; i <= 7; i++) {
                Member president = new Member("President " + i, MemberStatus.ACTIVE, LocalDate.now().plusMonths(i));
                Division division = new Division("Division " + i, "District " + i, president);
                division.addMember(new Member("Member " + i + "A", MemberStatus.ACTIVE, LocalDate.now().plusMonths(i + 1)));
                division.addMember(new Member("Member " + i + "B", MemberStatus.LAPSED, LocalDate.now().minusMonths(i)));
                association.addDivision(division);
            }
            associationRepository.save(association);

            Guest guestOne = new Guest("Maria Guest", GuestStatus.ATTENDING);
            Guest guestTwo = new Guest("Luis Guest", GuestStatus.NOT_ATTENDING);
            Guest guestThree = new Guest("Nora Guest", GuestStatus.NO_RESPONSE);
            guestRepository.saveAll(List.of(guestOne, guestTwo, guestThree));

            Speaker speakerOne = new Speaker("Irene Speaker", 45);
            Speaker speakerTwo = new Speaker("Omar Speaker", 60);
            Speaker speakerThree = new Speaker("Sara Speaker", 30);
            speakerRepository.saveAll(List.of(speakerOne, speakerTwo, speakerThree));

            Conference jpaConference = new Conference(
                    "JPA Summit",
                    LocalDate.now().plusDays(20),
                    180,
                    "Madrid",
                    List.of(speakerOne, speakerTwo));
            jpaConference.addGuest(guestOne);
            jpaConference.addGuest(guestThree);

            Conference securityConference = new Conference(
                    "Security Day",
                    LocalDate.now().plusDays(40),
                    120,
                    "Barcelona",
                    List.of(speakerThree));
            securityConference.addGuest(guestOne);
            securityConference.addGuest(guestTwo);

            Exhibition techExhibition = new Exhibition(
                    "Healthcare Tech Expo",
                    LocalDate.now().plusDays(60),
                    240,
                    "Valencia");
            techExhibition.addGuest(guestOne);
            techExhibition.addGuest(guestTwo);
            techExhibition.addGuest(guestThree);

            conferenceRepository.save(jpaConference);
            conferenceRepository.save(securityConference);
            exhibitionRepository.save(techExhibition);

            taskRepository.save(new BillableTask("Prepare workshop", LocalDate.now().plusDays(7), false, BigDecimal.valueOf(85.50)));
            taskRepository.save(new InternalTask("Update handbook", LocalDate.now().plusDays(14), false));
            taskRepository.save(new InternalTask("Archive old contacts", LocalDate.now().plusDays(21), true));

            System.out.println("Contacts: " + contactRepository.count());
            System.out.println("Associations: " + associationRepository.count());
            System.out.println("Divisions in District 1: " + divisionRepository.findByDistrict("District 1").size());
            System.out.println("Attending guests: " + guestRepository.findByStatus(GuestStatus.ATTENDING).size());
            System.out.println("Tasks: " + taskRepository.count());
        };
    }
}
