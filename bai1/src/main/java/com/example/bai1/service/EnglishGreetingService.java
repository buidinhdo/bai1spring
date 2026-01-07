package com.example.bai1.service;

import org.springframework.stereotype.Component;

@Component
public class EnglishGreetingService implements GreetingService {

    @Override
    public String greet() {
        return "Hello Spring MVC";
    }
}
