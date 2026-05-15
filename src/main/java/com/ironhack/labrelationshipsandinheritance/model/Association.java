package com.ironhack.labrelationshipsandinheritance.model;

import com.ironhack.labrelationshipsandinheritance.enums.MemberEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Association {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String name;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "association_id")
    private List<Division> divisions;
}
