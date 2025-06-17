package com.example.demo.service;

import com.example.demo.repository.speakerRepository;
import org.springframework.stereotype.Service;

@Service
public class speakerService {
    private final speakerRepository speakerRepository;

    public speakerService(speakerRepository speakerRepository) {
        this.speakerRepository = speakerRepository;
    }
}
