package com.example.neuronest.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RootController {

    @GetMapping("/")
    public Map<String, Object> root() {
        return Map.of(
            "service", "NeuroNest Backend",
            "status", "online",
            "routes", Map.of(
                "health", "/api/dashboard/test",
                "authLogin", "/api/auth/login",
                "authRegister", "/api/auth/register"
            )
        );
    }
}