package com.sistema.coxinha.model;

public abstract class Coxinha { 
    private final String sabor;
    private final Double preco;

    // Construtor necessário para as subclasses (Frango e Catupiry)
    public Coxinha(String sabor, Double preco) {
        this.sabor = sabor;
        this.preco = preco;
    }

    public String getSabor() { 
    	return sabor; 
    	
    }
    public Double getPreco() { 
    	return preco; 
    	
    }

    // TEMPLATE METHOD: final define um algoritmo rígido de passos de preparo
    public final String prepararLanche() {
        return fazerMassa() + ", " + adicionarRecheio() + ", " + fritar();
    }

    private String fazerMassa() {
        return "Preparando massa de batata";
    }

    private String fritar() {
        return "Fritando em óleo quente a 180°C";
    }

    // Passo abstrato que deixa para a classe filha implementa-la de forma customizada
    protected abstract String adicionarRecheio();
}
