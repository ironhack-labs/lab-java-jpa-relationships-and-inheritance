package com.example.prmodule.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class Name {
    private String salutation;
    private String firstName;
    private String middleName;
    private String lastName;
}