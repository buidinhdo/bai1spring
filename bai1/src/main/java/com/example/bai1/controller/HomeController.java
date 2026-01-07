package com.example.bai1.controller;

import com.example.bai1.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Autowired
    private GreetingService greetingService;

    @GetMapping("/")
    public String home() {
        String message = greetingService.greet();
        System.out.println(message); // In ra console
        return message;              // Hiển thị trên trình duyệt
    }
}
