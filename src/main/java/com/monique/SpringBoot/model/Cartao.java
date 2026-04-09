package com.monique.SpringBoot.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.text.DecimalFormat;
import java.time.LocalDate;

public class Cartao {
    private Long id;
    private LocalDate dataCadastro;
    private Boolean excluido;

    public Cartao(Long id, LocalDate dataCadastro, Boolean excluido) {
        this.id = id;
        this.dataCadastro = dataCadastro;
        this.excluido = excluido;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public Boolean getExcluido() {
        return excluido;
    }

    public void setExcluido(Boolean excluido) {
        this.excluido = excluido;
    }
}
