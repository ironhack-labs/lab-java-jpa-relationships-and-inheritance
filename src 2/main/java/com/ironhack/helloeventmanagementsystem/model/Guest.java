package com.ironhack.helloeventmanagementsystem.model;

import com.ironhack.helloeventmanagementsystem.enums.GuestStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "guests")
public class Guest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Enumerated(EnumType.STRING)
    private GuestStatus status;

    @ManyToMany(mappedBy = "guests", fetch = FetchType.LAZY)
    private List<Event> events = new ArrayList<>();


    //getter and setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GuestStatus getStatus() {
        return status;
    }

    public void setStatus(GuestStatus status) {
        this.status = status;
    }


    //constructors
    public Guest(String name, GuestStatus status) {
        this.name = name;
        this.status = (status!=null) ? status : GuestStatus.NO_RESPONSE;
    }

    public Guest(){}
}
