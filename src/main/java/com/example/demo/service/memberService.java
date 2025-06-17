package com.example.demo.service;

import com.example.demo.repository.memberRepository;
import org.springframework.stereotype.Service;

@Service
public class memberService {

    private final memberRepository memberRepository;

    public memberService(memberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }
}
