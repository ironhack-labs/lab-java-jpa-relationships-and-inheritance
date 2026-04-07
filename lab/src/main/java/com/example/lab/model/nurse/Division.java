package com.example.lab.model.nurse;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String district;

    @OneToOne(cascade = CascadeType.ALL)
    private Member president;

    @ManyToOne
    private Association association;

    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL)
    private List<Member> members;

    public Division() {
    }

    public Division(Long id, String name, String district, Member president, Association association, List<Member> members) {
        this.id = id;
        this.name = name;
        this.district = district;
        this.president = president;
        this.association = association;
        this.members = members;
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

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public Member getPresident() {
        return president;
    }

    public void setPresident(Member president) {
        this.president = president;
    }

    public Association getAssociation() {
        return association;
    }

    public void setAssociation(Association association) {
        this.association = association;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }
}
