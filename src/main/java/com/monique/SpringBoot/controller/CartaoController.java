package com.monique.SpringBoot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cartao")
public class CartaoController {
    @GetMapping
    public List<String> listaCartoes(){
        return List.of();
    }

}
