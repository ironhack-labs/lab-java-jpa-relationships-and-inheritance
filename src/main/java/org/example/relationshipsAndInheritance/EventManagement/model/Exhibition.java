package org.example.relationshipsAndInheritance.EventManagement.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Exhibition extends Event{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;





}
