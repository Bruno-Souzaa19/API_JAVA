package com.example.minha_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Olá, Bruno! 🚀 Sua API em Java com Spring Boot está funcionando!";

    }
}
