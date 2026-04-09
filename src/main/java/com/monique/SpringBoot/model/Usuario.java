package com.monique.SpringBoot.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.text.DecimalFormat;
import java.time.LocalDate;

public class Usuario {
    private int id;
    private String nomeCompleto;
    private String email;
    private String senha;
    private LocalDate dataUltimaAtualizacao;
    private LocalDate dataCadastro;
    private String fotoUrl;
}
