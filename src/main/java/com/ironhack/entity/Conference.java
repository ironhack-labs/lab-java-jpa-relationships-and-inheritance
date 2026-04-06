package com.ironhack.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("CONFERENCE")
public class Conference extends Event {
    @ManyToMany
    @JoinTable(name = "conference_speakers",
            joinColumns = @JoinColumn(name = "conference_id"),
            inverseJoinColumns = @JoinColumn(name = "speaker_id"))
    private Set<Speaker> speakers = new HashSet<>();

    public Conference() {}
    public Conference(String title, String location, Set<Speaker> speakers) {
        super(title, location);
        this.speakers = speakers;
    }

    public Set<Speaker> getSpeakers() {
        return speakers;
    }

    public void setSpeakers(Set<Speaker> speakers) {
        this.speakers = speakers;
    }
}
