package com.example.demo.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Conference extends Event{
    @OneToMany(cascade= CascadeType.ALL)
    @JoinColumn(name="conference_id")
    private List<Speaker> speakers=new ArrayList<>();
    public Conference(){}
    public Conference(String title, LocalDate date, String location, List<Guest> guests, Integer duration, List<Speaker> speakers){
        super(title,date, location,guests,duration);
        this.speakers=speakers;
    }

    public List<Speaker> getSpeakers() {
        return speakers;
    }

    public void setSpeakers(List<Speaker> speakers) {
        this.speakers = speakers;
    }
}
