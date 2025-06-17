package com.example.demo.service;

import com.example.demo.repository.guestRepository;
import org.springframework.stereotype.Service;

@Service
public class guestService {
    private final guestRepository guestRepository;

    public guestService(guestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }
}

