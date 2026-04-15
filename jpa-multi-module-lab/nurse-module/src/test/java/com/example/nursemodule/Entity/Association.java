package com.example.nursemodule.Entity;

import jakarta.persistence.*;
import lombok.Data;
import net.bytebuddy.implementation.bytecode.Division;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Association {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(mappedBy = "association", cascade = CascadeType.ALL)
    private List<Division> divisions = new ArrayList<>();
}