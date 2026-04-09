package com.example.demo.entities;

import com.example.demo.enums.Guest_status;
import jakarta.persistence.*;

@Entity
public class Guest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length=100)
    private String name;
    @Enumerated(EnumType.STRING)
    private Guest_status status;
    public Guest() {}
    public Guest(String name, Guest_status status){
        this.name=name;
        this.status=status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Guest_status getStatus() {
        return status;
    }

    public void setStatus(Guest_status status) {
        this.status = status;
    }
}
