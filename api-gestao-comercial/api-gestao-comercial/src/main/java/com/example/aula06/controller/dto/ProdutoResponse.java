package com.example.aula06.controller.dto;

public class ProdutoResponse {
    private Integer id;
    private String name;
    private Integer valor;
    private Integer categoriaId;

    public ProdutoResponse(Integer id, String name, int valor, int categoriaId) {
        this.id = id;
        this.name = name;
        this.valor = valor;
        this.categoriaId = categoriaId;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    public int getValor() {
        return valor;
    }
    public void setValor(int valor) {
        this.valor = valor;
    }


    public int getCategoriaId() {
        return categoriaId;
    }
    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }

    
    
    
}
