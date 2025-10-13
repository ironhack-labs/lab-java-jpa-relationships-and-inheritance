package com.ironhack.helloeventmanagementsystem.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conferences")
public class Conference extends Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    //getters and setters
    @Override
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    //constructors
    public Conference(String title, LocalDate date, int duration, String location, List<Guest> guests, List<Speaker> speakers) {
        super(title, date, duration, location, guests);
    }

    public Conference(){}
}
