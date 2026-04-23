package com.example.aula06.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aula06.controller.dto.ProdutoRequest;
import com.example.aula06.controller.dto.ProdutoResponse;
import com.example.aula06.model.entity.Produto;
import com.example.aula06.model.mapper.ProdutoMapper;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping(value = "/produto", produces = "application/json")


public class ProdutoController {
   private List<Produto> produtos = new ArrayList<>();
   private Integer contador = 1;

   @PostMapping(consumes = "application/json")
public ProdutoResponse criarproduto(@Valid  @RequestBody ProdutoRequest req){
   Produto produto = ProdutoMapper.toEntity(req, contador++);
   produtos.add(produto);

   return ProdutoMapper.toResponse(produto);
}
  @GetMapping("/{id}")
  public ProdutoResponse buscaporid(@PathVariable Integer id){
   for (Produto p : produtos){
      if (p.getId().equals(id)){
         return ProdutoMapper.toResponse(p);
      }
   }
   throw new RuntimeException("Produto não encontrado");
  }

}




