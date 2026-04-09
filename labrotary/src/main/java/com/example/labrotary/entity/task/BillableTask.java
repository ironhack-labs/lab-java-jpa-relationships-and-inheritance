package com.example.labrotary.entity.task;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Subclass for billable tasks with additional hourlyRate field.
 * Stored in the same table as Task, distinguished by discriminator "BILLABLE".
 */
@Entity
@DiscriminatorValue("BILLABLE")
@Getter
@Setter
@NoArgsConstructor
public class BillableTask extends Task {

    private BigDecimal hourlyRate;

    public BillableTask(String title, LocalDate dueDate, boolean completed, BigDecimal hourlyRate) {
        super(null, title, dueDate, completed, null);
        this.hourlyRate = hourlyRate;
    }
}