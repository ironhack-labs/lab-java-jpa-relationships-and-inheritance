package com.ironhack.demo.event;

import java.time.LocalDate;
import java.util.List;

public class Exhibition extends Event {
    public Exhibition() {
    }

    public Exhibition(Long id, String title, LocalDate date, Integer duration, String location, List<Guest> guests) {
        super(id, title, date, duration, location, guests);
    }
}
