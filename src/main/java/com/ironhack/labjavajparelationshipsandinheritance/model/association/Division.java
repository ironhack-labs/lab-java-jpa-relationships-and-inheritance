package com.ironhack.labjavajparelationshipsandinheritance.model.association;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String district;

    @ManyToOne
    private Association association;

    @OneToMany(mappedBy = "division")
    private List<Member> members;

    @OneToOne
    private Member president;
}
