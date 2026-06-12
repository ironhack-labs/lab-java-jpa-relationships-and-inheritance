package com.ironhack.lab.model.task;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("INTERNAL")
public class InternalTask extends Task {

    public InternalTask() {
        super();
    }

    public InternalTask(String title, LocalDate dueDate, boolean completed) {
        super(title, dueDate, completed);
    }

    @Override
    public String toString() {
        return "InternalTask{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", dueDate=" + getDueDate() +
                '}';
    }
}

