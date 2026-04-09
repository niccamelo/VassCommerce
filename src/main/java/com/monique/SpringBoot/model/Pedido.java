package com.monique.SpringBoot.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.text.DecimalFormat;
import java.time.LocalDate;

public class Pedido {
    private Long id;
    private LocalDate dataCadastro;
    private Double valorTotal;

    public Pedido(Double valorTotal, LocalDate dataCadastro, Long id) {
        this.valorTotal = valorTotal;
        this.dataCadastro = dataCadastro;
        this.id = id;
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

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
}
