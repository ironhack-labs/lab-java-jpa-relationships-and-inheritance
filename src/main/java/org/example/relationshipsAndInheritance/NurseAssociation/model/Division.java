package org.example.relationshipsAndInheritance.NurseAssociation.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String district;
    private String president;

    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL)
    private List<Member> members;


    @ManyToOne
    @JoinColumn(name = "association_id")
    private Association association;

}
