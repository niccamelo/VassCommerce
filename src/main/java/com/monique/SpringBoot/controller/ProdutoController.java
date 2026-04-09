package com.monique.SpringBoot.controller;

import com.monique.SpringBoot.model.Produtos;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private List<Produtos> banco = new ArrayList<>();
    private Long contador = 1L;


    @GetMapping
    public List<Produtos> listar() {
        return banco;
    }


    @PostMapping
    public ResponseEntity<Produtos> criar(@Valid @RequestBody Produtos produtos) {
        produtos.setId(contador++);
        banco.add(produtos);
        return ResponseEntity.status(201).body(produtos);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Produtos> buscar(@PathVariable Long id) {

        return banco.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Produtos> atualizar(
            @PathVariable Long id,
            @RequestBody Produtos produtoAtualizado
    ) {

        for (Produtos p : banco) {
            if (p.getId().equals(id)) {
                p.setNome(produtoAtualizado.getNome());
                p.setValor(produtoAtualizado.getValor());
                p.setCategoriaId(produtoAtualizado.getCategoriaId());
                return ResponseEntity.ok(p);
            }
        }

        return ResponseEntity.notFound().build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        boolean removido = banco.removeIf(p -> p.getId().equals(id));

        if (removido) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}