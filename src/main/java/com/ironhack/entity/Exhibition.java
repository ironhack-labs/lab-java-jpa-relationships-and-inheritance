package com.ironhack.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("EXHIBITION")
public class Exhibition extends Event {
    public Exhibition() {}
    public Exhibition(String title, String location) {
        super(title, location);
    }
}
