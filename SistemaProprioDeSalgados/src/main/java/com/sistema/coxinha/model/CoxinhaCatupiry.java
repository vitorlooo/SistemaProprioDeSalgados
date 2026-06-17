package com.sistema.coxinha.model;

public class CoxinhaCatupiry extends Coxinha {
    public CoxinhaCatupiry() {
        super("Catupiry", 6.00);
    }

    @Override
    protected String adicionarRecheio() {
        return "Adicionando recheio de catupiry original";
    }
}
