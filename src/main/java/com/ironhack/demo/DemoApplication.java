package com.ironhack.demo;

import com.ironhack.demo.nurse.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	@Autowired
	private AssociationRepository associationRepository;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	@Override
	public void run(String... args) throws Exception {
		Association association = new Association();
		association.setName("Nurse Association of Spain");
		for (int i = 1; i <= 7; i++) {
			Division division = new Division();
			division.setName("Division " + i);
			division.setDistrict("District " + i);
			division.setPresident("President " + i);
			division.setAssociation(association);

			Member member = new Member();
			member.setName("Member " + i);
			member.setStatus(Status.ACTIVE);
			member.setRenewalDate(LocalDate.now());
			member.setDivision(division);
			division.getMembers().add(member);
			association.getDivisions().add(division);
		}
		associationRepository.save(association);

		System.out.println("Succes");
	}
}
