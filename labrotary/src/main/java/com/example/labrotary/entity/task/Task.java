package com.example.labrotary.entity.task;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Root Task entity using SINGLE_TABLE inheritance strategy.
 * This is the recommended and simplest strategy for this lab.
 * All subclasses (BillableTask and InternalTask) will be stored in a single "tasks" table.
 */
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "task_type", discriminatorType = DiscriminatorType.STRING)
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private LocalDate dueDate;
    private boolean completed;

    @Enumerated(EnumType.STRING)
    private TaskStatus status = TaskStatus.OPEN;
}