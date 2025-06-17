package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class guest {

    @Id
    @GeneratedValue
    private long id;
    private String name;

    @Enumerated(EnumType.STRING)
    private guestStatus status;
}
