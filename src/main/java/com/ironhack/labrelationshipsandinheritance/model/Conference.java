package com.ironhack.labrelationshipsandinheritance.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Conference extends  Event {

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "conference_speaker", joinColumns = @JoinColumn(name = "conference_id"),
            inverseJoinColumns = @JoinColumn(name = "speaker_id"))
    private List<Speaker> speakers;
}
