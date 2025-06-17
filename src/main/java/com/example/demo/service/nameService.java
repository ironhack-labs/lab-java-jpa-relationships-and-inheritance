package com.example.demo.service;

import com.example.demo.repository.nameRepository;
import org.springframework.stereotype.Service;

@Service
public class nameService {

    private final nameRepository repository;

    public nameService(nameRepository repository) {
        this.repository = repository;
    }
}
