package com.example.demo.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "guests")
public class Guest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 20)
    private String title;
    @Enumerated(EnumType.STRING)
    private GuestStatus guestStatus;
    @ManyToMany(mappedBy = "guests")
    private List<Event> events;

    public Guest(){}

    public Guest(Long id, String title, GuestStatus guestStatus, List<Event> events) {
        this.id = id;
        this.title = title;
        this.guestStatus = guestStatus;
        this.events = events;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public GuestStatus getGuestStatus() {
        return guestStatus;
    }

    public void setGuestStatus(GuestStatus guestStatus) {
        this.guestStatus = guestStatus;
    }

    public List<Event> getEvents() {
        return events;
    }

    public void setEvents(List<Event> events) {
        this.events = events;
    }
}
