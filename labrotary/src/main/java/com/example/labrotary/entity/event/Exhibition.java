package com.example.labrotary.entity.event;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;

@Entity
@DiscriminatorValue("EXHIBITION")
@Getter
@Setter
@NoArgsConstructor
public class Exhibition extends BaseEvent {

    public Exhibition(String title, LocalDate date, Integer duration, String location) {
        super(null, title, date, duration, location, new ArrayList<>());
    }
}