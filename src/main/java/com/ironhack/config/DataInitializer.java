package com.ironhack.config;

import com.ironhack.config.initializer.AssociationDataInitializer;
import com.ironhack.config.initializer.ContactDataInitializer;
import com.ironhack.config.initializer.EventDataInitializer;
import com.ironhack.config.initializer.TaskDataInitializer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initDatabase(
            ContactDataInitializer contactDataInitializer,
            AssociationDataInitializer associationDataInitializer,
            EventDataInitializer eventDataInitializer,
            TaskDataInitializer taskDataInitializer
    ) {
        return args -> {
            contactDataInitializer.initialize();
            associationDataInitializer.initialize();
            eventDataInitializer.initialize();
            taskDataInitializer.initialize();
        };
    }
}