package com.ironhack.hellopr.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "contacts")
public class Contact{
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank (message = "Company's name cannot be blank")
    private String company;

    @NotBlank (message = "Position cannot be blank")
    private String title;

    @Embedded
    private Name name;


    //getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Name getContactsName() {
        return name;
    }

    public void setContactsName(Name contactsName) {
        this.name = contactsName;
    }


    //constructors

    public Contact(Long id, String company, String title, Name contactsName) {
        this.id = id;
        this.company = company;
        this.title = title;
        this.name = contactsName;
    }

    public Contact(){}
}