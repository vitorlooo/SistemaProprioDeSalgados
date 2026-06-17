package com.sistema.coxinha.model;

public class CoxinhaFactory {
    public static Coxinha criarCoxinha(String sabor) {
        if ("Frango".equalsIgnoreCase(sabor)) {
            return new CoxinhaFrango();
        } else if ("Catupiry".equalsIgnoreCase(sabor)) {
            return new CoxinhaCatupiry();
        } else {
            throw new IllegalArgumentException("Sabor de coxinha indisponível: " + sabor);
        }
    }
}
