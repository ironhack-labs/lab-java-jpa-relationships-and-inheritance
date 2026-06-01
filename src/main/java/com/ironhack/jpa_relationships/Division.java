package com.ironhack.jpa_relationships;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String district;

    @OneToOne(cascade = CascadeType.ALL)
    private Member president;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Member> members = new ArrayList<>();

    public Division() {
    }

    public Division(String name, String district, Member president) {
        this.name = name;
        this.district = district;
        this.president = president;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDistrict() {
        return district;
    }

    public Member getPresident() {
        return president;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public void setPresident(Member president) {
        this.president = president;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }
}