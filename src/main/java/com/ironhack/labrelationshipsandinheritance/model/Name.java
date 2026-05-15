package com.ironhack.labrelationshipsandinheritance.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
public class Name {

    private String salutation;
    private String firstName;
    private String middleName;
    private String lastName;
}
