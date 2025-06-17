package com.example.demo.service;

import com.example.demo.repository.divisionRepository;
import org.springframework.stereotype.Service;

@Service
public class divisionService {

    private final divisionRepository divisionRepository;

    public divisionService(divisionRepository divisionRepository) {
        this.divisionRepository = divisionRepository;
    }
}
