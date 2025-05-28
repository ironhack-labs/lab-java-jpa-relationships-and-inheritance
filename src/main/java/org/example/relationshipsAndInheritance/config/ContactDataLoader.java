package org.example.relationshipsAndInheritance.config;



import org.example.relationshipsAndInheritance.PublicRelationsContactSystem.model.Contact;
import org.example.relationshipsAndInheritance.PublicRelationsContactSystem.model.Name;
import org.example.relationshipsAndInheritance.PublicRelationsContactSystem.repository.ContactRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcOperations;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ContactDataLoader implements CommandLineRunner {

    private final ContactRepository contactRepository;
    private final NamedParameterJdbcOperations namedParameterJdbcOperations;

    public ContactDataLoader(ContactRepository contactRepository, NamedParameterJdbcOperations namedParameterJdbcOperations) {
        this.contactRepository = contactRepository;
        this.namedParameterJdbcOperations = namedParameterJdbcOperations;
    }

    @Override
    public void run(String... args) throws Exception {


        List<Contact> contacts = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            Contact contact = new Contact();

            Name name = new Name();
            name.setSalutation(String.valueOf(i));
            name.setFirstName("FirstName" + i);
            name.setMiddleName("MiddleName" + i);
            name.setLastName("LastName" + i);

            contact.setName(name);
            contact.setTitle("PDG " + i);

            contacts.add(contact);
        }

        contactRepository.saveAll(contacts);
    }
}
