package com.example.lab.model.task;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("INTERNAL")
public class InternalTask extends Task {
}