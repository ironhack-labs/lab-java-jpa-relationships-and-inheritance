package org.ironhack.relationship.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conference")
public class Conference  extends Event{

    @OneToMany(mappedBy ="conference", cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY)
    private List<Speaker> speakers=new ArrayList<>();

    public Conference() {}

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
