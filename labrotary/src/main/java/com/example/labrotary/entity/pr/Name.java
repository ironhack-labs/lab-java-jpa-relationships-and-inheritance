package com.example.labrotary.entity.pr;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Embeddable object for person's full name with salutation.
 * This is embedded inside Contact entity.
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Name {

    private String salutation;   // Mr., Mrs., Dr., etc.
    private String firstName;
    private String middleName;
    private String lastName;
}