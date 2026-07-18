package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/hello")
    public Map<String, Object> hello() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello Reyyy");
        response.put("status", "success");
        response.put("timestamp", LocalDateTime.now());

        return response;
    }

    @GetMapping("/test")
    public String test() {
        return "Hello Babu Gowda Spring Boot is running!";
    }
}

