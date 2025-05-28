package org.example.relationshipsAndInheritance.config;


import org.example.relationshipsAndInheritance.EventManagement.model.Conference;
import org.example.relationshipsAndInheritance.EventManagement.model.Exhibition;
import org.example.relationshipsAndInheritance.EventManagement.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class EventDataLoader implements CommandLineRunner {

    private final EventRepository eventRepository;
    private final ConferenceRepository conferenceRepository;
    private final ExhibitionRepository exhibitionRepository;
    private final GuestRepository guestRepository;
    private final SpeakerRepository speakerRepository;

    public EventDataLoader(EventRepository eventRepository, ConferenceRepository conferenceRepository, ExhibitionRepository exhibitionRepository, GuestRepository guestRepository, SpeakerRepository speakerRepository) {
        this.eventRepository = eventRepository;
        this.conferenceRepository = conferenceRepository;
        this.exhibitionRepository = exhibitionRepository;
        this.guestRepository = guestRepository;
        this.speakerRepository = speakerRepository;
    }


    @Override
    public void run(String... args) throws Exception {


        List<Conference> conferences = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            Conference conference = new Conference();

            conference.setTitle(String.valueOf(i));
            conference.setDate(LocalDate.now());
            conference.setDuration(Integer.valueOf(String.valueOf(i)));
            conference.setLocation(String.valueOf(i));
            conference.setGuests(guestRepository.findAll());
            conference.setSpeakers(speakerRepository.findAll());


            conferences.add(conference);


            List<Exhibition> exhibitions = new ArrayList<>();

            for (int l = 1; l <= 3; l++) {
                Exhibition exhibition = new Exhibition();

                exhibition.setTitle(String.valueOf(l));
                exhibition.setDate(LocalDate.now());
                exhibition.setDuration(Integer.valueOf(String.valueOf(i)));
                exhibition.setLocation(String.valueOf(l));
                exhibition.setGuests(guestRepository.findAll());

                exhibitions.add(exhibition);

                conferenceRepository.saveAll(conferences);
                exhibitionRepository.saveAll(exhibitions);
            }
        }
    }
}



