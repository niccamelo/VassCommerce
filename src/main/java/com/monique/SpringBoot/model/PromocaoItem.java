package com.monique.SpringBoot.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.text.DecimalFormat;
import java.time.LocalDate;

public class PromocaoItem {
    private int id;
    private Double valorPromocao;
    private LocalDate dataCadastro;
    private LocalDate dataUltimaAtualizacao;
}
