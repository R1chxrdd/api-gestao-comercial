package com.example.aula06.controller;



import java.util.List;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aula06.model.entity.Pedido;

import java.util.ArrayList;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    private List<Pedido> pedidos = new ArrayList<>();

    public PedidoController(){
        Pedido p1 = new Pedido(1, " 1° Pedido");
        Pedido p2 = new Pedido(2, "2° Pedido");

        pedidos.add(p1);
        pedidos.add(p2);
    }

    @PutMapping
    public Pedido Cadastrar(@RequestBody Pedido Cadastrado){
        pedidos.add(Cadastrado);
        return Cadastrado;
    }
    
}
