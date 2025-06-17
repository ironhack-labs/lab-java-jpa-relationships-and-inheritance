package com.example.demo.service;

import com.example.demo.repository.associationRepository;
import org.springframework.stereotype.Service;

@Service
public class associationService {

    private final associationRepository associationRepository;

    public associationService(associationRepository associationRepository) {
        this.associationRepository = associationRepository;
    }
}
