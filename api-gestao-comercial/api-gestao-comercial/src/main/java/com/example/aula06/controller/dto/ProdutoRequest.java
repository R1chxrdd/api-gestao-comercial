package com.example.aula06.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProdutoRequest {
    @NotBlank(message = "O produto deve ser informado")
    @Size(max = 35, message = "O produto deverá ter 5 caracteres no máx")
    private String name;

    @NotBlank(message = "A descrição deve ser informada")
    @Size(max = 35, message = "A descrição deverá ter no maximo 35 caracteres")
    private String descricao;

    @NotNull(message = "A categoria deve ser informada")
    private Integer categoriaId;
    
    @NotNull(message = "O valor deve ser informado")
    private Integer valor;
    
    
    public ProdutoRequest() {
    }


    public ProdutoRequest(String name, String descricao, Integer categoriaId, Integer valor){
        this.name = name;
        this.descricao = descricao;
        this.categoriaId = categoriaId;
        this.valor = valor;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    public Integer getCategoriaId() {
        return categoriaId;
    }


    public void setCategoriaId(Integer categoriaId) {
        this.categoriaId = categoriaId;
    }


    public Integer getValor() {
        return valor;
    }


    public void setValor(Integer valor) {
        this.valor = valor;
    }

    

    


}
