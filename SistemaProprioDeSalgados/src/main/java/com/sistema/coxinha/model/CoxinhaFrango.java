package com.sistema.coxinha.model;

public class CoxinhaFrango extends Coxinha {
    public CoxinhaFrango() {
        super("Frango", 5.00);
    }

    @Override
    protected String adicionarRecheio() {
        return "Adicionando frango desfiado com tempero da casa";
    }
}
