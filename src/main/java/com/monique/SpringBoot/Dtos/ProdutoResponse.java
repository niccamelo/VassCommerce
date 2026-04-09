package com.monique.SpringBoot.Dtos;

import java.text.DecimalFormat;

public class ProdutoResponse {
    private Long id;
    private String nome;
    private Double valor;
    private Long categoriaId;

    public ProdutoResponse(Long id, String nome, Double valor, Long categoriaId) {
        this.id = id;
        this.nome = nome;
        this.valor = valor;
        this.categoriaId = categoriaId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getValor() {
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
