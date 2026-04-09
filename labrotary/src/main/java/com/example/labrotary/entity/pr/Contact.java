package com.example.labrotary.entity.pr;

import jakarta.persistence.*;
import lombok.*;

/**
 * Contact entity for Public Relations system.
 * Demonstrates use of @Embedded object.
 */
@Entity
@Table(name = "contacts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String company;
    private String title;

    @Embedded
    private Name name;

    public Contact(String company, String title, Name name) {
        this.company = company;
        this.title = title;
        this.name = name;
    }
}