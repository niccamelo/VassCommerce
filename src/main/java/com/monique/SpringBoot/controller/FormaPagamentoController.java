package com.monique.SpringBoot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pagamento")
public class FormaPagamentoController {

    @GetMapping("/clientes/{id}/formaDePagamento")
    public List<String> buscarFormaDePagamento(@PathVariable Long id){
        return List.of();
    }

}
