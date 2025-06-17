package com.example.demo.service;

import com.example.demo.repository.conferenceRepository;
import org.springframework.stereotype.Service;

@Service
public class conferenceService {

    private final conferenceRepository conferenceRepository;

    public conferenceService(conferenceRepository conferenceRepository) {
        this.conferenceRepository = conferenceRepository;
    }
}
