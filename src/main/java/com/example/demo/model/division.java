package com.example.demo.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class division {

    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String district;

    @OneToOne
    private member president;

    @OneToMany(fetch = FetchType.LAZY)
    private List<member> members;
}
