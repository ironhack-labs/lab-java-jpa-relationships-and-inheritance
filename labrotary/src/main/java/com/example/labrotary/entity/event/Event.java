package com.example.labrotary.entity.event;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;

@Entity
@DiscriminatorValue("GENERAL_EVENT")
@Getter
@Setter
@NoArgsConstructor
public class Event extends BaseEvent {

    public Event(String title, LocalDate date, Integer duration, String location) {
        super(null, title, date, duration, location, new ArrayList<>());
    }
}