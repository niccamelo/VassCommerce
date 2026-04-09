package com.monique.SpringBoot.controller;

import com.monique.SpringBoot.model.Categoria;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    @GetMapping
    public List<Categoria> categoriaList() {
        return List.of();
    }

    @GetMapping(params = "nome")
    public String buscarPorNome(@RequestParam String nome){
        return "Categoria: " + nome;
    }

    @GetMapping("/{id}/Produtos")
    public List<String> listaProdutosCategoria(@PathVariable Long id){
        return List.of();
    }

    @GetMapping("{id}/produtos/filtro")
    public List<String> filtrarProdutos(
            @PathVariable Long id,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Double valorMinimo,
            @RequestParam(required = false) Double valorMaximo
    ){
        return List.of(
                "categoria: " + id,
                "Nome: " + nome,
                "Min: " + valorMinimo,
                "Max: " + valorMaximo
        );
    }

}
