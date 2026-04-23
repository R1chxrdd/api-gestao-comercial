package com.example.aula06.model.entity;


import java.util.List;
import java.util.ArrayList;

public class Estado {
    private int id;
    private String name;
    private List<Cidade> cidades = new ArrayList<>();

    public Estado(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId() {return id;}
    public String getName() {return name;}

    public List<Cidade> getCidade() {return cidades;}
    
}
