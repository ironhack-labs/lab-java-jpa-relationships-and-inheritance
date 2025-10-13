package com.ironhack.taskmanagementsystem.model;

import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class InternalTask extends Task{
    //constructors
    public InternalTask(String title, LocalDate dueDate, boolean isCompleted) {
        super(title, dueDate, isCompleted);
    }

    public InternalTask(){}
}