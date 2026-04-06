package com.example.demo.task3;

import java.util.Set;

import org.springframework.data.mapping.AccessOptions.GetOptions.GetNulls;

import jakarta.persistence.*;


@Entity
@Table(name = "conferences")
public class Conference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable(name = "conference_speaker",
               joinColumns = @JoinColumn(name = "conference_id"), 
               inverseJoinColumns = @JoinColumn(name = "speaker_id")
               )
    private Set<Speaker> speakers;


}
