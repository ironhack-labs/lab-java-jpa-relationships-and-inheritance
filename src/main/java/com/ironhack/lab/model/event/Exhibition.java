package com.ironhack.lab.model.event;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "exhibitions")
public class Exhibition extends Event {

    public Exhibition() {
        super();
    }

    public Exhibition(String title, LocalDate date, Integer duration, String location) {
        super(title, date, duration, location);
    }

    @Override
    public String toString() {
        return "Exhibition{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", date=" + getDate() +
                ", location='" + getLocation() + '\'' +
                '}';
    }
}

