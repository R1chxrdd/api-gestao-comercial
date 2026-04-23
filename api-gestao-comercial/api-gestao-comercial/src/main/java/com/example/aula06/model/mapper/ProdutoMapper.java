package com.example.aula06.model.mapper;

import com.example.aula06.controller.dto.ProdutoRequest;
import com.example.aula06.controller.dto.ProdutoResponse;
import com.example.aula06.model.entity.Produto;

public class ProdutoMapper {
    public static Produto toEntity(ProdutoRequest req, Integer novoId){
        Produto produto = new Produto();

        produto.setId(novoId);
        produto.setName(req.getName());
        produto.setDescricao(req.getDescricao());
        produto.setCategoriaId(req.getCategoriaId());
        produto.setValor(req.getValor());

        return produto;
    }

    public static ProdutoResponse toResponse(Produto p){
        return new ProdutoResponse(p.getId(),p.getName(),p.getValor(),p.getCategoriaId());
    }
    
}
