package com.example.demo.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;

@Embeddable
public class name {
    private String salutation;
    private String firstName;
    private String middleName;
    private String lastName;

}
