package com.ironhack.labjava.entity;

import com.ironhack.labjava.entity.Event;
import com.ironhack.labjava.enums.GuestStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "guests")
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private GuestStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private Event event;

    public Guest() {
    }

    public Guest(String name, GuestStatus status) {
        this.name = name;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public GuestStatus getStatus() {
        return status;
    }

    public Event getEvent() {
        return event;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(GuestStatus status) {
        this.status = status;
    }

    public void setEvent(Event event) {
        this.event = event;
    }
}