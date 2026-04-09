package com.monique.SpringBoot.mapper;

import com.monique.SpringBoot.Dtos.ProdutoCreateRequest;
import com.monique.SpringBoot.Dtos.ProdutoResponse;
import com.monique.SpringBoot.model.Produtos;

public class ProdutoMapper {

    public static Produtos toModel(ProdutoCreateRequest req, Long id) {
        Produtos p = new Produtos();
        p.setId(id);
        p.setNome(req.getNome());
        p.setValor(req.getValor());
        p.setCategoriaId(req.getCategoriaId());
        return p;
    }

    public static ProdutoResponse toResponse(Produtos p) {
        return new ProdutoResponse(
                p.getId(),
                p.getNome(),
                p.getValor(),
                p.getCategoriaId()
        );
    }
}