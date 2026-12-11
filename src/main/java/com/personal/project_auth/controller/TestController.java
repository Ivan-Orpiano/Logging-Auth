package com.personal.project_auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/public")
    public Map<String, String> publicEndpoint() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Public endpoint accessible");
        return response;
    }

    @GetMapping("/secured")
    public Map<String, String> securedEndpoint() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Secured endpoint accessible - JWT verified");
        return response;
    }
}
