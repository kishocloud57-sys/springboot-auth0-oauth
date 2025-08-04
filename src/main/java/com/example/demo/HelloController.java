package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello() {
        return "🔒 Secured Hello from Auth0-protected Spring Boot API!";
    }

    @GetMapping("/public")
    public String test() {
        return "🔓 This is a public test endpoint.";
    }

}
