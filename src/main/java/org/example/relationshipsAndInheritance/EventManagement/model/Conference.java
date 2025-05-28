package org.example.relationshipsAndInheritance.EventManagement.model;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Conference extends Event{


    @OneToMany(mappedBy = "conference",cascade = CascadeType.ALL)
    private List<Speaker> speakers=new ArrayList<>();

}
