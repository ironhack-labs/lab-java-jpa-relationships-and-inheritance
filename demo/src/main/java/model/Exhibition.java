package com.example.lab.model.event;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Exhibition extends Event {
    // Add custom fields here if needed later, satisfies base structure requirement
    public Exhibition() {}

    public Exhibition(String title, LocalDate date, Integer duration, String location) {
        super(title, date, duration, location);
    }
}