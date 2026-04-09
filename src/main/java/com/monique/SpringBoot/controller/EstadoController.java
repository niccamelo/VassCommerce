package com.monique.SpringBoot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/estado")
public class EstadoController {


    @GetMapping("/estado/{id}/cidade")
    public List<String> estadoCidade(@PathVariable Long id ){
        return List.of();
    }

    @GetMapping
    public List<String> listarEstados() {
        return List.of("RJ", "SP", "MG");
    }

    @GetMapping("/{id}/cidade")
    public List<String> listarCidades(@PathVariable Long id) {
        return List.of("Volta Redonda", "Rio de Janeiro");
    }
}
