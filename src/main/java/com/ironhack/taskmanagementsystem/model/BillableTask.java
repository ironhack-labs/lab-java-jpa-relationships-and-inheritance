package com.ironhack.taskmanagementsystem.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class BillableTask extends Task{
    @PositiveOrZero
    private BigDecimal hourlyRate;


    //getters and setters
    public BigDecimal getHourlyRate(){
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate){
        this.hourlyRate = hourlyRate;
    }


    //constructors
    public BillableTask(String title, LocalDate dueDate, boolean isCompleted, BigDecimal hourlyRate){
        super(title, dueDate, isCompleted);
        this.hourlyRate = hourlyRate;
    }

    public BillableTask(){}
}