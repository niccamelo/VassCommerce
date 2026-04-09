package com.monique.SpringBoot.controller;

import com.monique.SpringBoot.model.Cliente;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @GetMapping("/{id}/Clientes")
    public List<String> buscarClientes(@PathVariable Long id){
        return List.of();
    }

    @PutMapping("/{id}")
    public Cliente editarCliente(
            @PathVariable Long id,
            @RequestBody Cliente cliente
    ){
        cliente.setId(id);
        return cliente;
    }

    @DeleteMapping("/{id}")
    public String deletarCliente(@PathVariable Long id){
        return "Cliente foi deletado" + id;
    }
}
