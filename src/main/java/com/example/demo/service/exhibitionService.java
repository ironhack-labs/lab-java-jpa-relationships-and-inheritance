package com.example.demo.service;

import com.example.demo.repository.exhibitionRepository;
import org.springframework.stereotype.Service;

@Service
public class exhibitionService {

    private final exhibitionRepository exhibitionRepository;

    public exhibitionService(exhibitionRepository exhibitionRepository) {
        this.exhibitionRepository = exhibitionRepository;
    }
}
