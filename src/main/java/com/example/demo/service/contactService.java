package com.example.demo.service;

import com.example.demo.repository.contactRepository;
import org.springframework.stereotype.Service;

@Service
public class contactService {

    private final contactRepository contactRepository;

    public contactService(contactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }
}
