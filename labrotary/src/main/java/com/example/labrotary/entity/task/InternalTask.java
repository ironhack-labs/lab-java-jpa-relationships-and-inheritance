package com.example.labrotary.entity.task;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

import java.time.LocalDate;

/**
 * Subclass for internal tasks with no additional fields.
 * Stored in the same table as Task, distinguished by discriminator "INTERNAL".
 */
@Entity
@DiscriminatorValue("INTERNAL")
@Getter
@Setter
@NoArgsConstructor
public class InternalTask extends Task {

    public InternalTask(String title, LocalDate dueDate, boolean completed) {
        super(null, title, dueDate, completed, null);
    }
}