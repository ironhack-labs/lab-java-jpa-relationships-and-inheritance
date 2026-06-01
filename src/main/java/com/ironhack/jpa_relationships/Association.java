package com.ironhack.jpa_relationships;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Association {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Division> divisions = new ArrayList<>();

    public Association() {
    }

    public Association(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Division> getDivisions() {
        return divisions;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDivisions(List<Division> divisions) {
        this.divisions = divisions;
    }
}