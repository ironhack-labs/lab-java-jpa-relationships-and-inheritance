package org.ironhack.collections.lab.event.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Conference extends Event {

    @OneToMany(cascade = CascadeType.ALL)
    private List<Speaker> speakers;

    public Conference() {}

    public void setSpeakers(List<Speaker> speakers) {
        this.speakers = speakers;
    }
}
