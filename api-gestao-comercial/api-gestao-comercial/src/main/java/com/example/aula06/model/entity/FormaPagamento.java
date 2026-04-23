package com.example.aula06.model.entity;

public class FormaPagamento {
    private int id;
    private String name;

    public FormaPagamento(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId() {return id;}
    public String getName() {return name;}

    public void setName(String name){
        this.name = name;}
    
}
