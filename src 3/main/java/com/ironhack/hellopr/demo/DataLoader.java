package com.ironhack.hellopr.demo;

import com.ironhack.hellopr.enums.MemberStatusEnum;
import com.ironhack.hellopr.model.Association;
import com.ironhack.hellopr.model.Division;
import com.ironhack.hellopr.model.Member;
import com.ironhack.hellopr.repository.AssociationRepository;
import com.ironhack.hellopr.repository.DivisionRepository;
import com.ironhack.hellopr.repository.MemberRepository;
import org.hibernate.annotations.FractionalSeconds;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataLoader{
    @Bean
    CommandLineRunner loadData(MemberRepository memberRepository,
                               DivisionRepository divisionRepository,
                               AssociationRepository associationRepository){
        return args -> {
            Association association1 = associationRepository.save(new Association("American Nurses Association"));

            Division division1 = divisionRepository.save(new Division("Division_1,", "Kentucky", association1));
            Division division2 = divisionRepository.save(new Division("Division_2,", "Kentucky", association1));
            Division division3 = divisionRepository.save(new Division("Division_3,", "Oklahoma", association1));
            Division division4 = divisionRepository.save(new Division("Division_4,", "Oklahoma", association1));
            Division division5 = divisionRepository.save(new Division("Division_5,", "Texas", association1));
            Division division6 = divisionRepository.save(new Division("Division_6,", "California", association1));
            Division division7 = divisionRepository.save(new Division("Division_7,", "Texas", association1));

            Member member1 = memberRepository.save(new Member("Helen Smith", MemberStatusEnum.ACTIVE, LocalDate.of(2032, 11, 15), division1));
            Member member2 = memberRepository.save(new Member("Ashley Leighton", MemberStatusEnum.ACTIVE, LocalDate.of(2032, 11, 15), division2));
            Member member3 = memberRepository.save(new Member("Sara Surdon", MemberStatusEnum.ACTIVE, LocalDate.of(2032, 11, 15), division3));
            Member member4 = memberRepository.save(new Member("Kathy Kellen", MemberStatusEnum.ACTIVE, LocalDate.of(2032, 11, 15), division4));
            Member member5 = memberRepository.save(new Member("Anthony Thomas", MemberStatusEnum.ACTIVE, LocalDate.of(2032, 11, 15), division5));
            Member member6 = memberRepository.save(new Member("Dude Beretto", MemberStatusEnum.ACTIVE, LocalDate.of(2032, 11, 15), division6));
            Member member7 = memberRepository.save(new Member("Helen Sinatra", MemberStatusEnum.ACTIVE, LocalDate.of(2032, 11, 15), division7));

            division1.setPresident(member1);
            division2.setPresident(member2);
            division3.setPresident(member3);
            division4.setPresident(member4);
            division5.setPresident(member5);
            division6.setPresident(member6);
            division7.setPresident(member7);

            divisionRepository.saveAll(List.of(division1, division2, division3, division4, division5, division6, division7));
        };
    }
}
