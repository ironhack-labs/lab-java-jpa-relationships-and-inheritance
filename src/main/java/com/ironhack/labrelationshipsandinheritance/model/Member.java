package com.ironhack.labrelationshipsandinheritance.model;

import com.ironhack.labrelationshipsandinheritance.enums.MemberEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private MemberEnum status;


    private LocalDate renewalDate;

}
