package com.example.lab.model.nurse;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Association {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "association_id")
    private List<Division> divisions = new ArrayList<>();

    public Association() {}

    public Association(String name) {
        this.name = name;
    }

    public void addDivision(Division division) {
        this.divisions.add(division);
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Division> getDivisions() { return divisions; }
}