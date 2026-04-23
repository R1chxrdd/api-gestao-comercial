package com.example.aula06.model.entity;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int id;
    private String name;
    private List<FormaPagamento> pagamentos = new ArrayList<>();
    private Endereco endereco;
    private List<Pedido> pedidos = new ArrayList<>();
    
    public Cliente(int id, String name){
        this.id = id;
        this.name = name;
    }


    public int getId() { return id;}
    public String getName() { return name;}
    public void setName(String name){
        this.name = name;
    }
    

    public List<FormaPagamento> getFormaPagamento(){
        return pagamentos;
    }


    public Endereco getEndereco(){
        return endereco;
    }
    public void setEndereco(Endereco endereco){
        this.endereco = endereco;
    }

    public List<Pedido> getPedido() {return pedidos;}






}
