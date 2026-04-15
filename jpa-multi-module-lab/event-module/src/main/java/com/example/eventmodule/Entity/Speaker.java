package com.example.eventmodule.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Speaker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer presentationDuration;
}