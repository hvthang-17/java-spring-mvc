package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Hello Spring Boot with M!";
    }

    @GetMapping("/user")
    public String userPage() {
        return "Only user can access this page!";
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "Only admin can access this page!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Thang Hoang";
    }
}
