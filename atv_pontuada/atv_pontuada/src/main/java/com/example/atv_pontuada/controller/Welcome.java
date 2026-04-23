package com.example.atv_pontuada.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Welcome {

    @GetMapping("/")
    public String mensagem(){
        return "Bem-Vindo!";
    }

    @GetMapping("/dev")
    public String nome(){
        return "Meu nome é Gabrielle!";
    }

}
