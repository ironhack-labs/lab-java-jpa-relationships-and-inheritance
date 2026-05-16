package com.workshop.labjpa_ri.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Conference extends Event {

    @OneToMany(mappedBy = "conference", cascade = CascadeType.ALL)
    private List<Speaker> speakers;

    public Conference() {}

    public Conference(String title, java.time.LocalDate date, Integer duration, String location, List<Guest> guests, List<Speaker> speakers) {
        super(title, date, duration, location, guests);
        this.speakers = speakers;
    }

    public List<Speaker> getSpeakers() {
        return speakers;
    }

    public void setSpeakers(List<Speaker> speakers) {
        this.speakers = speakers;
    }
}