package com.example.aula06.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aula06.model.entity.Cliente;
import com.example.aula06.model.entity.Endereco;
import com.example.aula06.model.entity.FormaPagamento;
import com.example.aula06.model.entity.Pedido;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/cliente")
public class ClienteController {
    private List<Cliente> clientes = new ArrayList<>();
    
    public ClienteController(){
        Cliente c1 = new Cliente(1, "Richard");
        Cliente c2 = new Cliente(2, "Ana paula");

        c1.getFormaPagamento().add(new FormaPagamento(1, "Cartão de credito"));
        c2.getFormaPagamento().add(new FormaPagamento(2,"Cartão de Débito"));

        c1.setEndereco(new Endereco(1, "Rua Arminda Catanhede - 644"));
        c2.setEndereco(new Endereco(2, "Centro - 324"));

        c1.getPedido().add(new Pedido(1, "1° Pedido"));
        c2.getPedido().add(new Pedido(2, "2° Pedido"));

        clientes.add(c1);
        clientes.add(c2);
    }


    @GetMapping("/{id}")
    public Cliente BuscaCliente(@PathVariable int id){
        for (Cliente c : clientes){
            if (c.getId() == id){
                return c;
            }
        }
        return null;
    }

    @PutMapping("/{id}")
    public Cliente AtualizarCliente(@PathVariable int id, @RequestBody Cliente AtualizadoCliente){
        for (Cliente c : clientes){
            if(c.getId() == id){
                c.setName(AtualizadoCliente.getName());
                return c;
            }
        }
        return null;
        
    }


    @DeleteMapping("/{id}")
    public String DeletaCliente(@PathVariable int id){
        for (Cliente c : clientes){
            if( c.getId() == id){
                clientes.remove(c);
                return "Cliente removido com sucesso";
            }
        }
        return "Cliente não encontrado";
    }


    @GetMapping("/{id}/forma-de-pagamento")
    public List<FormaPagamento> ListaPagamentos(@PathVariable int id){
        for (Cliente c : clientes){
            if (c.getId() == id){
                return c.getFormaPagamento();
            }
        }
        return new ArrayList<>();
    }

    @PostMapping("/{id}/forma-de-pagamento")
    public List<FormaPagamento> Adicionar(@PathVariable int id, @RequestBody FormaPagamento Adicionado){
        for (Cliente c : clientes){
            if (c.getId() == id){
                c.getFormaPagamento().add(Adicionado);
                return c.getFormaPagamento();
            }
        }
        return new ArrayList<>();

    } 

    @PutMapping("/{id}/forma-de-pagamento/{idForma}")
    public FormaPagamento AtualizarPagamento(@PathVariable int id,@PathVariable int idForma,@RequestBody FormaPagamento Atualizado){
        for (Cliente c : clientes){
            if (c.getId() == id){
                for (FormaPagamento f : c.getFormaPagamento()){
                    if (f.getId() == idForma){
                         f.setName(Atualizado.getName());
                          return f;
                    }
                }

            }
        }
        return null;
    }

    @DeleteMapping("/{id}/forma-de-pagamento/{idForma}")
    public String DeletaFormaPagamento(@PathVariable int id, @PathVariable int idForma){
        for (Cliente c : clientes){
            if (c.getId() == id){
                boolean removido = c.getFormaPagamento().removeIf(f -> f.getId() == idForma);
                return removido ? "Removido" : "Não Encontrado";
            }
        }
        return "Cliente não encontrado";
    }

    @GetMapping("/{id}/endereço")
    public Endereco BuscaEndereco(@PathVariable int id){
        for(Cliente c : clientes){
            if(c.getId() == id){
                return c.getEndereco();
            }
        }
        return null;

    }

    @PutMapping("/{id}/endereco")
    public Endereco AtualizaCliente(@PathVariable int id, @RequestBody Endereco Atualizado){
        for (Cliente c : clientes){
            if(c.getId() == id){
                c.setEndereco(Atualizado);
                return Atualizado; 
            }
        }
        return null;
    }

    @GetMapping("/{id}/pedido")
    public List<Pedido> BuscaPedido(@PathVariable int id){
        for (Cliente c : clientes){
            if(c.getId() == id){
                return c.getPedido();
            }
        }
        return null;
    }






    
}
