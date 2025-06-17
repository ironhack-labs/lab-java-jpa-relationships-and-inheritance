package com.example.demo.model;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;

import javax.lang.model.element.Name;

@Entity
public class contact {

    @Id
    @GeneratedValue
    private Long id;
    private String company;
    private String title;

    @Embedded
    private Name name;
}
