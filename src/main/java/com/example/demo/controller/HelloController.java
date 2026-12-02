package com.example.demo.controller;

import org.springframework.boot.SpringBootVersion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
// api 응답용 컨트롤러
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        String bootVersion = SpringBootVersion.getVersion();
        String javaVersion = System.getProperty("java.version");
        return "Spring Boot " + bootVersion + " / Java " + javaVersion;
    }
}
