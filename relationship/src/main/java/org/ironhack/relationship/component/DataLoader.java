package org.ironhack.relationship.component;

import org.ironhack.relationship.entity.Association;
import org.ironhack.relationship.entity.Division;
import org.ironhack.relationship.entity.Member;
import org.ironhack.relationship.enums.Status;
import org.ironhack.relationship.repository.AssociationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final AssociationRepository associationRepository;

    public DataLoader(AssociationRepository associationRepository) {
        this.associationRepository = associationRepository;
    }

    @Override
    public void run(String... args) {

        Association association = new Association("Nurse Association of Spain");

        for (int i = 1; i <= 7; i++) {
            Division division = new Division("Division " + i, "District " + i);

            Member member = new Member(
                    "Member " + i,
                    Status.ACTIVE,
                    LocalDate.now().plusYears(1)
            );

            division.addMember(member);
            division.setPresident(member);

            association.addDivision(division);
        }

        associationRepository.save(association);
    }
}