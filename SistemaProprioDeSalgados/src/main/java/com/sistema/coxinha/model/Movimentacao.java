package com.sistema.coxinha.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Movimentacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime data;
    private Double valorNota;
    private String tipoSabor;

    @ManyToOne 
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public Movimentacao() {
    	
    }

    public void processarTransacao() {
        
    }

    // Getters e Setters
    public Long getId() { 
    	return id; 
    	
    }
    public void setId(Long id) { 
    	this.id = id; 
    	
    }
    public LocalDateTime getData() { 
    	return data; 
    	
    }
    public void setData(LocalDateTime data) { 
    	this.data = data; 
    	
    }
    public Double getValorNota() { 
    	return valorNota; 
    	
    }
    public void setValorNota(Double valorNota) { 
    	this.valorNota = valorNota; 
    	
    }
    public String getTipoSabor() { 
    	return tipoSabor; 
    	
    }
    public void setTipoSabor(String tipoSabor) { 
    	this.tipoSabor = tipoSabor; 
    	
    }
    public Cliente getCliente() { 
    	return cliente; 
    	
    }
    public void setCliente(Cliente cliente) { 
    	this.cliente = cliente; 
    	
    }
}
