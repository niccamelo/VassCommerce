package com.monique.SpringBoot.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Pedido")
public class PedidosController {


    @PostMapping("/pedido")
    public String criarPedido(@RequestBody String pedido) {
        return "Pedido criado";
    }


    @GetMapping("/cliente/{id}/pedido")
    public List<String> listarPedidos(@PathVariable Long id) {
        return List.of("Pedido 1", "Pedido 2");
    }


    @GetMapping(value = "/cliente/{id}/pedido", params = {"datainicio", "datafinal"})
    public List<String> listarPedidosPorPeriodo(
            @PathVariable Long id,
            @RequestParam String datainicio,
            @RequestParam String datafinal
    ) {
        return List.of("Pedido filtrado por data");
    }
}
