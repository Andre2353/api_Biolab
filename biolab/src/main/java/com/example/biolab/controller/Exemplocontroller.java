package com.example.biolab.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Exemplocontroller {

    @GetMapping(value="/msg")
    public String mostrarmsg(){
        return "olá mundo";
    }
    @PostMapping
    public String criar(@RequestBody String nome, String email){
        return "Criado com sucesso "+ "nome e email sâo"+ nome + email ;
    }

}
