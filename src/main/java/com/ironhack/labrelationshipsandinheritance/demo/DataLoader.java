package com.ironhack.labrelationshipsandinheritance.demo;

import com.ironhack.labrelationshipsandinheritance.model.Conference;
import com.ironhack.labrelationshipsandinheritance.model.Speaker;
import com.ironhack.labrelationshipsandinheritance.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final AssociationRepository associationRepository;
    private final ContactRepository contactRepository;
    private final DivisionRepository divisionRepository;
    private final EventRepository eventRepository;
    private final GuestRepository guestRepository;
    private final MemberRepository memberRepository;
    private final SpeakerRepository speakerRepository;

    @Override
    public void run(String... args) throws Exception {
        //Creamos Speaker 1
        var speaker1 = new Speaker();
        speaker1.setName("Pedro Lopez");
        speaker1.setPresentationDuration(5);

        speaker1 = speakerRepository.save(speaker1);

        var conference1 = new Conference();

        conference1.setTitle("Conferencia Prueba");
        conference1.setDate(LocalDate.now());
        conference1.setDuration(3);
        conference1.setLocation("Miami");

        //creamos lista de speakers
        List<Speaker> speakers = new ArrayList<>();

        //agregamos speaker1 a la lista
        speakers.add(speaker1);

        //asignamos la lista de speakers al evento
        conference1.setSpeakers(speakers);

        //guardamos el evento
        eventRepository.save(conference1);

    }


}
