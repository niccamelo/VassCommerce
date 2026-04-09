package com.monique.SpringBoot.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.text.DecimalFormat;

public class Cliente {
    private Long id;
    private String foto;
    private String cpf;

    public Cliente(Long id, String foto, String cpf) {
        this.id = id;
        this.foto = foto;
        this.cpf = cpf;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
}
