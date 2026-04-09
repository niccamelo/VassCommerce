package com.monique.SpringBoot.model;


import org.springframework.format.annotation.DateTimeFormat;


import java.text.DecimalFormat;
import java.time.LocalDate;

public class Produtos {


    private Long id;
    private String nome;
    private String descricao;
    private String foto;
    private LocalDate dataCadastro;
    private LocalDate ultimaAtualizacao;
    private Double valor;
    private Long categoriaId;


    public Produtos(Long id, String nome, String descricao, String foto, LocalDate dataCadastro, LocalDate ultimaAtualizacao, Double valor, Long categoriaId) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.foto = foto;
        this.dataCadastro = dataCadastro;
        this.ultimaAtualizacao = ultimaAtualizacao;
        this.valor = valor;
        this.categoriaId = categoriaId;
    }

    public Produtos() {

    }




    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public LocalDate getUltimaAtualizacao() {
        return ultimaAtualizacao;
    }

    public void setUltimaAtualizacao(LocalDate ultimaAtualizacao) {
        this.ultimaAtualizacao = ultimaAtualizacao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
