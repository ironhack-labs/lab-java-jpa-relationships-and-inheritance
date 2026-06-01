package com.ironhack.jpa_relationships;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class JpaRelationshipsApplication {

	public static void main(String[] args) {
		SpringApplication.run(JpaRelationshipsApplication.class, args);
	}

	@Bean
	CommandLineRunner run(ContactRepository contactRepository,
						  AssociationRepository associationRepository,
						  ConferenceRepository conferenceRepository,
						  ExhibitionRepository exhibitionRepository) {
		return args -> {

			// Contact samples
			Contact contact1 = new Contact("Nike", "Manager",
					new Name("Ms.", "Mina", "J", "Kim"));
			Contact contact2 = new Contact("Amazon", "Developer",
					new Name("Mr.", "Jonas", "T", "Meyer"));
			Contact contact3 = new Contact("Google", "Designer",
					new Name("Dr.", "Sara", "L", "Smith"));

			contactRepository.save(contact1);
			contactRepository.save(contact2);
			contactRepository.save(contact3);


			// Association with 7 divisions
			Association association = new Association("Nurse Association of Spain");

			for (int i = 1; i <= 7; i++) {
				Member president = new Member(
						"President " + i,
						MemberStatus.ACTIVE,
						LocalDate.of(2027, 1, i)
				);

				Division division = new Division(
						"Division " + i,
						"District " + i,
						president
				);

				Member member = new Member(
						"Member " + i,
						MemberStatus.ACTIVE,
						LocalDate.of(2027, 2, i)
				);

				division.getMembers().add(member);
				association.getDivisions().add(division);
			}

			associationRepository.save(association);


			// Event samples
			Guest guest1 = new Guest("Maria", GuestStatus.ATTENDING);
			Guest guest2 = new Guest("Tom", GuestStatus.NO_RESPONSE);
			Guest guest3 = new Guest("Sam", GuestStatus.NOT_ATTENDING);

			Speaker speaker1 = new Speaker("Alice", 45);
			Speaker speaker2 = new Speaker("David", 30);
			Speaker speaker3 = new Speaker("Nina", 60);

			Conference conference1 = new Conference(
					"Tech Conference",
					LocalDate.of(2026, 6, 10),
					180,
					"Berlin"
			);

			conference1.getGuests().add(guest1);
			conference1.getGuests().add(guest2);
			conference1.getSpeakers().add(speaker1);
			conference1.getSpeakers().add(speaker2);

			Conference conference2 = new Conference(
					"Health Conference",
					LocalDate.of(2026, 7, 12),
					120,
					"Madrid"
			);

			conference2.getGuests().add(guest3);
			conference2.getSpeakers().add(speaker3);

			Exhibition exhibition1 = new Exhibition(
					"Art Exhibition",
					LocalDate.of(2026, 8, 20),
					90,
					"Paris"
			);

			Guest guest4 = new Guest("Laura", GuestStatus.ATTENDING);
			exhibition1.getGuests().add(guest4);

			conferenceRepository.save(conference1);
			conferenceRepository.save(conference2);
			exhibitionRepository.save(exhibition1);
		};

	}
}