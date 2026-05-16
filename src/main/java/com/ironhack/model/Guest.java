package com.ironhack.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Guest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name")
    private String name;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusGuest status;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private Event event;

    public Guest() {}
    public Guest(String name, StatusGuest status) {
        this.name = name;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public StatusGuest getStatus() { return status; }
    public void setStatus(StatusGuest status) { this.status = status; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
}

class StatusGuest {
    public static final StatusGuest ATTENDING = new StatusGuest();
    public static final StatusGuest NOT_ATTENDING = new StatusGuest();
    public static final StatusGuest NO_RESPONSE = new StatusGuest();
}
