package model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String district;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "president_id")
    private Member president;

    // LAZY loading is best practice for collections to avoid heavy queries unless explicitly requested.
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "division_id") // Avoids creating an unnecessary join table
    private List<Member> members = new ArrayList<>();

    public Division() {}

    public Division(String name, String district, Member president) {
        this.name = name;
        this.district = district;
        this.president = president;
        this.members.add(president); // President is also a member
    }

    // Helper method to maintain clean association
    public void addMember(Member member) {
        this.members.add(member);
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public Member getPresident() { return president; }
    public void setPresident(Member president) { this.president = president; }
    public List<Member> getMembers() { return members; }
    public void setMembers(List<Member> members) { this.members = members; }
}