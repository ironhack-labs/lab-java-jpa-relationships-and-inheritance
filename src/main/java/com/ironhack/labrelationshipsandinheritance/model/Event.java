package com.ironhack.labrelationshipsandinheritance.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Data
@NoArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String title;
    private LocalDate date;
    private Integer duration;
    private String location;

    @ManyToMany(mappedBy = "events", fetch = FetchType.LAZY)
    private List<Guest> guests;

}
