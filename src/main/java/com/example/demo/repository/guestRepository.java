package com.example.demo.repository;

import com.example.demo.model.guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public interface guestRepository extends JpaRepository<guest, Long> {
}
