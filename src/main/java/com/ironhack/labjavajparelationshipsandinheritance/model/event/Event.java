package com.ironhack.labjavajparelationshipsandinheritance.model.event;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
@Entity

public class Event {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   private String title;
   private LocalDate date;
   private Integer duration;
   private String location;

   @ManyToMany
   private List<Guest> guests;
}
