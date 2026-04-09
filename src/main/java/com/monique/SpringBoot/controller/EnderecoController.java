package com.monique.SpringBoot.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/endereco")
public class EnderecoController {

    @GetMapping("/clientes/{id}/endereco")
    public List<String> buscarEnderecoCliente(@PathVariable Long id){
        return List.of();
    }

    @GetMapping("/{id}/endereco")
    public String buscarEndereco(@PathVariable Long id) {
        return "Endereço do cliente " + id;
    }

    // PUT /cliente/{id}/endereco
    @PutMapping("/{id}/endereco")
    public String atualizarEndereco(@PathVariable Long id, @RequestBody String endereco) {
        return "Endereço atualizado";
    }
}
