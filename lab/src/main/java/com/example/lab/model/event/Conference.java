package com.example.lab.model.event;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

import java.util.List;

public class Conference extends Event{

    @OneToMany(cascade = CascadeType.ALL)
    private List<Speaker> speakers;

    public Conference() {
    }

    public Conference(List<Speaker> speakers) {
        this.speakers = speakers;
    }

    public List<Speaker> getSpeakers() {
        return speakers;
    }

    public void setSpeakers(List<Speaker> speakers) {
        this.speakers = speakers;
    }
}
