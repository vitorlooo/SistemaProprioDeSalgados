package com.sistema.coxinha.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany; 
import jakarta.persistence.CascadeType; 
import java.util.List; 

@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Double saldo;
    private String senha; 

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Movimentacao> movimentacoes;

    public Cliente() {}
    
    public Cliente(Long id, String nome, Double saldo, String senha) {
        this.id = id;
        this.nome = nome;
        this.saldo = saldo;
        this.senha = senha;
    }

    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getNome() { 
        return nome; 
    }
    
    public void setNome(String nome) { 
        this.nome = nome; 
    }
    
    public Double getSaldo() { 
        return saldo; 
    }
    
    public void setSaldo(Double saldo) { 
        this.saldo = saldo; 
    }
    
    public String getSenha() { 
        return senha; 
    }
    
    public void setSenha(String senha) { 
        this.senha = senha; 
    } 
    
    public List<Movimentacao> getMovimentacoes() { 
        return movimentacoes; 
    }
    
    public void setMovimentacoes(List<Movimentacao> movimentacoes) { 
        this.movimentacoes = movimentacoes; 
    }
}
