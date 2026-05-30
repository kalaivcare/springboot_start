package com.example.demo.controller;
import java.util.Map;
import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/kalai")
    public String kalai() {
        String test="Message from Kalai!";
        return test;
    }
    @GetMapping("/hello")
    public Map<String, String> hello() {

        Map<String, String> response = new HashMap<>();
        response.put("message", "Hello Spring Boot");

        return response;
    }
    @GetMapping("/testendpoint")
    public Map<String, String> testEndpoint() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "This is a test endpoint");
        return response;
    }
}