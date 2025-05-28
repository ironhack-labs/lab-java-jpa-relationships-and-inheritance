package org.example.relationshipsAndInheritance.TaskManagementSystem.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class BillableTask extends Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal hourlyRate;

    public BillableTask(Long id, String title, LocalDate dueDate, boolean completed, BigDecimal hourlyRate) {
        super(id, title, dueDate, completed);
        this.hourlyRate = hourlyRate;
    }

    public BillableTask() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }
}
