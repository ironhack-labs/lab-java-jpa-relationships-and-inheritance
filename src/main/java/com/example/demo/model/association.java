package com.example.demo.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class association {

    @Id
    @GeneratedValue
    private long id;
    private String name;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<division> divisions;
}
