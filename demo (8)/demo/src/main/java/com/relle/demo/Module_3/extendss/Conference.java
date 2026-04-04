package com.relle.demo.Module_3.extendss;

import com.relle.demo.Module_3.Event;
import com.relle.demo.Module_3.Speaker;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Conference extends Event {

@ManyToMany
@JoinTable(
        name = "conference_speakers",
        joinColumns = @JoinColumn(name = "conference_id"),
        inverseJoinColumns = @JoinColumn(name = "speaker_id"))
private List<Speaker> speakers;


    public Conference() {}

    public List<Speaker> getSpeakers() {
        return speakers;
    }

    public void setSpeakers(List<Speaker> speakers) {
        this.speakers = speakers;
    }


}
