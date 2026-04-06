package com.ironhack.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
@DiscriminatorValue("INTERNAL")
public class InternalTask extends Task {
    public InternalTask() {}
    public InternalTask(String title, LocalDate dueDate, Boolean status) {
        super(title, dueDate, status);
    }
}
