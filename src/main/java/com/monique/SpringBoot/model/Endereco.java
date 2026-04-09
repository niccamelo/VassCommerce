package com.monique.SpringBoot.model;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Endereco {
    private Long id;
    private String rua;
    private int numero;
    private String cep;
    private String Complemento;
    private int telefone;
    private String bairro;
    private LocalDate dataCadastro;
    private LocalDate dataUltimaAtualizacao;

    public Endereco(Long id, String rua, int numero, String cep, String complemento, int telefone, String bairro, LocalDate dataCadastro, LocalDate dataUltimaAtualizacao) {
        this.id = id;
        this.rua = rua;
        this.numero = numero;
        this.cep = cep;
        Complemento = complemento;
        this.telefone = telefone;
        this.bairro = bairro;
        this.dataCadastro = dataCadastro;
        this.dataUltimaAtualizacao = dataUltimaAtualizacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getComplemento() {
        return Complemento;
    }

    public void setComplemento(String complemento) {
        Complemento = complemento;
    }

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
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
