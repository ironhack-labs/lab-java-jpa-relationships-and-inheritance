package com.example.demo.service;

import com.example.demo.repository.eventRepository;
import org.springframework.stereotype.Service;

@Service
public class eventService {

    private final eventRepository eventRepository;

    public eventService(eventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
}
