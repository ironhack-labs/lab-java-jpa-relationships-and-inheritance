package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class speaker {
    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String presentationDuration;
}
