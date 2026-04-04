package com.relle.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
		@Bean
		public CommandLineRunner runLabTwo(
				com.relle.demo.Module_2.Interfaces.AssociationRepository assocRepo,
				com.relle.demo.Module_2.Interfaces.DivisionRepository divRepo,
				com.relle.demo.Module_2.Interfaces.MemberRepository memberRepo) {

			return args -> {

				com.relle.demo.Module_2.Association association = new com.relle.demo.Module_2.Association();
				association.setName("Nurse Association of Spain");
				association = assocRepo.save(association);

				java.util.List<com.relle.demo.Module_2.Division> divisions = new java.util.ArrayList<>();

				for (int i = 1; i <= 7; i++) {

					com.relle.demo.Module_2.Member member = new com.relle.demo.Module_2.Member();
					member.setName("Nurse " + i);
					member.setStatus(com.relle.demo.Module_2.Status.ACTIVE);
					member.setRenewalDate(java.time.LocalDate.now());
					member = memberRepo.save(member);

					com.relle.demo.Module_2.Division division = new com.relle.demo.Module_2.Division();
					division.setName("Division " + i);
					division.setDistrict("District " + i);
					division.setPresident(member); // Assign the member as president

					java.util.List<com.relle.demo.Module_2.Member> membersList = new java.util.ArrayList<>();
					membersList.add(member);
					division.setMembers(membersList); // Add the member to the division's list

					division = divRepo.save(division);

					divisions.add(division);
				}

				association.setDivisions(divisions);
				assocRepo.save(association);

				System.out.println("SUCCESS! Module 2 Data has been saved to the database.");
			};
		}

}
