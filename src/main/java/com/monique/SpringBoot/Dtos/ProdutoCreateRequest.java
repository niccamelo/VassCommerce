package com.monique.SpringBoot.Dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.text.DecimalFormat;

public class ProdutoCreateRequest {
    @NotBlank(message = "nome é obrigatório")
    @Size(min = 3, max = 100)
    private String nome;

    @NotNull
    private Double valor;

    @NotNull
    private Long categoriaId;

    public ProdutoCreateRequest(String nome, Double valor, Long categoriaId) {
        this.nome = nome;
        this.valor = valor;
        this.categoriaId = categoriaId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public @NotNull(message = "valor é obrigatório") Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }
}
