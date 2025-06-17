package com.example.demo.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class event {

    @Id
    @GeneratedValue
    private long id;
    private String title;
    private LocalDate date;
    private Integer duration;
    private String location;

    @ManyToMany
    private List<guest> guests;
}
