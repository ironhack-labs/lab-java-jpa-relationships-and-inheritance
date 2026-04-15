package com.example.eventmodule.Entity;

import com.example.eventmodule.Enum.GuestStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Guest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Enumerated(EnumType.STRING)
    private GuestStatus status;
}