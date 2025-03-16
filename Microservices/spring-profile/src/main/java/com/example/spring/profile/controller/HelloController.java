package com.example.spring.profile.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Value("${environment}")
    private String environment;

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World! " + " You're in "  + environment;
    }
}
