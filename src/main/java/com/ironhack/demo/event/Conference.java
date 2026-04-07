package com.ironhack.demo.event;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Conference extends Event {

@OneToMany(cascade = CascadeType.ALL)
private List<Speaker>speakers=new ArrayList<>();

public Conference(){}


    public Conference(Long id, String title, LocalDate date, Integer duration, String location, List<Guest> guests, List<Speaker> speakers) {
        super(id, title, date, duration, location, guests);
        this.speakers = speakers;
    }

    public List<Speaker> getSpeakers() {
        return speakers;
    }

    public void setSpeakers(List<Speaker> speakers) {
        this.speakers = speakers;
    }
}
