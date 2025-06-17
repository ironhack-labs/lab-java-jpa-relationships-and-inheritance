package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jdk.jfr.Event;

import java.util.List;

@Entity
public class conference extends event {

    @ManyToMany
    private List<speaker> speakers;
}
