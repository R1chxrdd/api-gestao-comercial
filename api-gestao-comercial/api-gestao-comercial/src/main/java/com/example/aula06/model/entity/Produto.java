package com.example.aula06.model.entity;

public class Produto {
    private Integer id;
    private String name;
    private String descricao;
    private Integer valor;
    private Integer categoriaId;
    
    
    public Produto() {
    }

    public Produto(Integer id, String name, String descricao, Integer valor, Integer categoriaId){
        this.id = id;
        this.name = name;
        this.descricao = descricao;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getValor() {
        return valor;
    }

    public void setValor(Integer valor) {
        this.valor = valor;
    }

    public Integer getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Integer categoriaId) {
        this.categoriaId = categoriaId;
    }

    




    
}
