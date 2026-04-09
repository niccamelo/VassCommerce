package com.monique.SpringBoot.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TabelaPromocao {
    private Long id;
    private String nome;
    private String descicao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private LocalDate dataCadastro;
    private LocalDate dataUltimaAtualizacao;

    public TabelaPromocao(Long id, String nome, String descicao, LocalDate dataInicio, LocalDate dataFim, LocalDate dataCadastro, LocalDate dataUltimaAtualizacao) {
        this.id = id;
        this.nome = nome;
        this.descicao = descicao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.dataCadastro = dataCadastro;
        this.dataUltimaAtualizacao = dataUltimaAtualizacao;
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

    public String getDescicao() {
        return descicao;
    }

    public void setDescicao(String descicao) {
        this.descicao = descicao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public LocalDate getDataUltimaAtualizacao() {
        return dataUltimaAtualizacao;
    }

    public void setDataUltimaAtualizacao(LocalDate dataUltimaAtualizacao) {
        this.dataUltimaAtualizacao = dataUltimaAtualizacao;
    }
}
