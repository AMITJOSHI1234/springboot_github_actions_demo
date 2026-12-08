package com.example.demo.controller;

import com.example.demo.service.GreetingService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/apis")
public class GreetingController {

    private final GreetingService greetingServices;

    public GreetingController(GreetingService greetingService) {
        this.greetingServices = greetingService;
    }

    @GetMapping("/greets")
    public Map<String, String> greet(@RequestParam(required = false) String username) {
        return Map.of("message", greetingService.greet(username));
    }
}
