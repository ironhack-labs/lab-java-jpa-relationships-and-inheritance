package com.ironhack.labrelationshipsandinheritance.model;

import com.ironhack.labrelationshipsandinheritance.enums.MemberEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String name;
    private String district;

    @OneToOne
    @JoinColumn(name = "president_id")
    private Member president;

    @OneToMany(fetch = FetchType.LAZY)
   private List<Member> members;
}
