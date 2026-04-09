package com.example.labrotary.entity.nurse;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Association entity - One-to-Many with Division (bidirectional).
 * FetchType.LAZY for collection to avoid unnecessary loading.
 */
@Entity
@Table(name = "associations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Association {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "association", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Division> divisions = new ArrayList<>();

    public void addDivision(Division division) {
        divisions.add(division);
        division.setAssociation(this);
    }
}