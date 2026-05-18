package com.ironhack.labjavajparelationshipsandinheritance.model.event;


import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Conference extends Event {

    @ManyToMany
    private List<Speaker> speakers;
}