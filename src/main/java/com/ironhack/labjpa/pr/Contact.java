package com.ironhack.labjpa.pr;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Contact implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @Column(name = "company")
    private String company;
    
    @Column(name = "title")
    private String title;
    
    @Embedded
    private Name name;
    
    public Contact() {}
    
    public Contact(String company, String title, Name name) {
        this.company = company;
        this.title = title;
        this.name = name;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public Name getName() { return name; }
    public void setName(Name name) { this.name = name; }
}