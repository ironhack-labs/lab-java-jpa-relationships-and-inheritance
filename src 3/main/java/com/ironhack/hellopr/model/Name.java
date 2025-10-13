package com.ironhack.hellopr.model;

import com.ironhack.hellopr.enums.SalutationsEnum;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;

@Embeddable
public class Name{
    @Enumerated(EnumType.STRING)
    private SalutationsEnum salutation;

    @NotBlank (message = "First name cannot be blank")
    private String firstName;

    private String middleName;

    @NotBlank (message = "Last name cannot be blank")
    private String lastName;


    //getters and setters
    public SalutationsEnum getSalutation() {
        return salutation;
    }

    public void setSalutation(SalutationsEnum salutation) {
        this.salutation = salutation;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }


    //constructors
    public Name(SalutationsEnum salutation, String firstName, String middleName, String lastName) {
        this.salutation = salutation;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    public Name(){}
}

