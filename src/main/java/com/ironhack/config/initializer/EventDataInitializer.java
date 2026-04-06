package com.ironhack.config.initializer;

import com.ironhack.entity.Conference;
import com.ironhack.entity.Exhibition;
import com.ironhack.entity.Guest;
import com.ironhack.entity.Speaker;
import com.ironhack.model.GuestStatus;
import com.ironhack.repository.ConferenceRepository;
import com.ironhack.repository.ExhibitionRepository;
import com.ironhack.repository.GuestRepository;
import com.ironhack.repository.SpeakerRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Component
public class EventDataInitializer {
    private final ConferenceRepository conferenceRepository;
    private final ExhibitionRepository exhibitionRepository;
    private final GuestRepository guestRepository;
    private final SpeakerRepository speakerRepository;

    public EventDataInitializer(
            ConferenceRepository conferenceRepository,
            ExhibitionRepository exhibitionRepository,
            GuestRepository guestRepository,
            SpeakerRepository speakerRepository
    ) {
        this.conferenceRepository = conferenceRepository;
        this.exhibitionRepository = exhibitionRepository;
        this.guestRepository = guestRepository;
        this.speakerRepository = speakerRepository;
    }

    public void initialize() {
        if (conferenceRepository.count() > 0 || exhibitionRepository.count() > 0) {
            return;
        }

        Speaker speakerOne = new Speaker("Dr. Sarah Lee", 45);
        Speaker speakerTwo = new Speaker("James Patel", 30);
        Speaker speakerThree = new Speaker("Marta Gomez", 35);
        speakerRepository.save(speakerOne);
        speakerRepository.save(speakerTwo);
        speakerRepository.save(speakerThree);

        Set<Speaker> conferenceSpeakers = new HashSet<>();
        conferenceSpeakers.add(speakerOne);
        conferenceSpeakers.add(speakerTwo);
        conferenceSpeakers.add(speakerThree);

        Conference conference = new Conference("Spring Health Summit", "Madrid", conferenceSpeakers);
        conference.setDate(LocalDate.now().plusWeeks(2));
        conference.setDuration(240);
        conferenceRepository.save(conference);

        Exhibition exhibitionOne = new Exhibition("Medical Equipment Expo", "Barcelona");
        exhibitionOne.setDate(LocalDate.now().plusWeeks(4));
        exhibitionOne.setDuration(360);
        exhibitionRepository.save(exhibitionOne);

        Exhibition exhibitionTwo = new Exhibition("Healthcare Innovation Fair", "Valencia");
        exhibitionTwo.setDate(LocalDate.now().plusWeeks(6));
        exhibitionTwo.setDuration(300);
        exhibitionRepository.save(exhibitionTwo);

        guestRepository.save(new Guest("Ana Torres", GuestStatus.ATTENDING, conference));
        guestRepository.save(new Guest("Miguel Santos", GuestStatus.NO_RESPONSE, exhibitionOne));
        guestRepository.save(new Guest("Lucia Perez", GuestStatus.NOT_ATTENDING, exhibitionTwo));
    }
}
