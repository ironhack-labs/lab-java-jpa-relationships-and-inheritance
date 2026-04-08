package org.ironhack.collections.lab.task.entity;

import jakarta.persistence.Entity;


import java.math.BigDecimal;

@Entity
public class BillableTask extends Task {
    private BigDecimal hourlyRate;

    public BillableTask() {}

    public BillableTask(String title, java.time.LocalDate dueDate, boolean completed, BigDecimal hourlyRate) {
        super(title, dueDate, completed);
        this.hourlyRate = hourlyRate;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }
}
