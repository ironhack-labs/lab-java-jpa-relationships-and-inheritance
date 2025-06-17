package com.example.demo.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class member {

    @Id
    @GeneratedValue
    private Long id;
    private String name;

    @Enumerated(EnumType.STRING)
    private memberStatus status;

    private LocalDate renewalDate;
}
