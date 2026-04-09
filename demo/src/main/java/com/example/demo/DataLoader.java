package com.example.demo;

import com.example.demo.entities.*;
import com.example.demo.enums.*;
import com.example.demo.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ContactRepository contactRepository;
    private final AssociationRepository associationRepository;
    private final EventRepository eventRepository;
    private final TaskRepository taskRepository;
    private final GuestRepository guestRepository;
    private final DivisionRepository divisionRepository;

    public DataLoader(ContactRepository contactRepository,
                      AssociationRepository associationRepository,
                      EventRepository eventRepository,
                      TaskRepository taskRepository,
                      GuestRepository guestRepository,
                      DivisionRepository divisionRepository) {
        this.contactRepository = contactRepository;
        this.associationRepository = associationRepository;
        this.eventRepository = eventRepository;
        this.taskRepository = taskRepository;
        this.guestRepository = guestRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        contactRepository.save(new Contact("Google", "Engineer", new Name("Mr.", "Shebnem", "M.", "Muradova")));
        contactRepository.save(new Contact("Microsoft", "Developer", new Name("Ms.", "Aysel", "K.", "Aliyeva")));
        contactRepository.save(new Contact("Amazon", "Architect", new Name("Dr.", "Zaur", null, "Hasanov")));

        Association nurseAssoc = new Association();
        nurseAssoc.setName("Nurse Association of Spain");

        for (int i = 1; i <= 7; i++) {
            Member president = new Member("President " + i, Status.ACTIVE, LocalDate.now());
            Member member = new Member("Nurse Member " + i, Status.ACTIVE, LocalDate.now());

            List<Member> memberList = new ArrayList<>();
            memberList.add(member);

            Division div = new Division("Division " + i, "District " + i, memberList, president);
            nurseAssoc.getDivisions().add(div);
        }
        associationRepository.save(nurseAssoc);

        Conference javaConf = new Conference();
        javaConf.setTitle("Spring Boot Masters");
        javaConf.setDate(LocalDate.now().plusMonths(2));
        javaConf.setLocation("Baku Hub");

        Guest g1 = new Guest("Ali", Guest_status.ATTENDING);
        javaConf.setGuests(List.of(g1));

        Speaker s1 = new Speaker("John Doe", 45);
        javaConf.setSpeakers(List.of(s1));

        eventRepository.save(javaConf);

        taskRepository.save(new BillableTask("Client Project", LocalDate.now().plusDays(10), false, new BigDecimal("75.50")));

        InternalTask internal = new InternalTask();
        internal.setTitle("Office Cleanup");
        internal.setDueDate(LocalDate.now());
        internal.setCompleted(true);
        taskRepository.save(internal);

        List<Division> district1Divs = divisionRepository.findByDistrict("District 1");
        List<Guest> attendingGuests = guestRepository.findByStatus(Guest_status.ATTENDING);

        System.out.println("Data loading complete.");
    }
}