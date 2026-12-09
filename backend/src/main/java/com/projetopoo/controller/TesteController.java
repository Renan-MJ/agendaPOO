package com.projetopoo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteController {
    
    @GetMapping("/hello")
    public String saudacao() {
        return "Olá! Meu projeto customizado Spring Boot está funcionando no VS Code!";
    }

}