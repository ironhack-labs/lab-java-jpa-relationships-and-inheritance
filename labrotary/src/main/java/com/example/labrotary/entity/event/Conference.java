package com.example.labrotary.entity.event;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("CONFERENCE")
@Getter
@Setter
@NoArgsConstructor
public class Conference extends BaseEvent {

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
            name = "conference_speakers",
            joinColumns = @JoinColumn(name = "conference_id"),
            inverseJoinColumns = @JoinColumn(name = "speaker_id")
    )
    private List<Speaker> speakers = new ArrayList<>();

    public Conference(String title, LocalDate date, Integer duration, String location) {
        super(null, title, date, duration, location, new ArrayList<>());
    }
}