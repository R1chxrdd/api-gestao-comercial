package com.example.aula06.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aula06.model.entity.Cidade;
import com.example.aula06.model.entity.Estado;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;

@RestController
@RequestMapping("estado")
public class EstadoController {
    private List<Estado> estados = new ArrayList<>();
    

    public EstadoController(){
        Estado e1 = new Estado(1, "RJ");
        Estado e2 = new Estado(2, "SP");

        e1.getCidade().add(new Cidade(1, "Rio de Janeiro"));
        e2.getCidade().add(new Cidade(2,"São paulo" ));

        estados.add(e1);
        estados.add(e2);

    }

    @GetMapping
    public List<Estado> BuscarEstado(){
        return estados;
    }

    @GetMapping("/{id}/cidade")
    public List<Cidade> BuscarCidade(@PathVariable int id){
        for (Estado e : estados){
            if (e.getId() == id){
                return e.getCidade();
            }
        }
        return null;
    }
    
}
