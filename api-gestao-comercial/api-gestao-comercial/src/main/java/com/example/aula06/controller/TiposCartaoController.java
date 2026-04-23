package com.example.aula06.controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aula06.model.entity.TiposCartao;

@RestController
@RequestMapping("/tipocartao")
public class TiposCartaoController {
    private List<TiposCartao> tiposcartaos = new ArrayList<>();

    public TiposCartaoController(){
        TiposCartao t1 =  new TiposCartao(1, "Credito");
        TiposCartao t2 = new TiposCartao(2, "Débito");

        tiposcartaos.add(t1);
        tiposcartaos.add(t2);
    }
    



    @GetMapping
    public List<TiposCartao> BuscarTiposCartao(){
        return tiposcartaos;
    }
}
