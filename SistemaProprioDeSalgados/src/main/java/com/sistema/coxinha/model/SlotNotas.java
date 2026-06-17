package com.sistema.coxinha.model;

import java.util.Map;
import java.util.HashMap;

public class SlotNotas {
    private Map<Integer, Integer> cedulasDisponiveis = new HashMap<>();
    public boolean validarTroco(Double valor) { 
    	return true; 
    
    }
    public void atualizarEstoque(Double valor) {
    }
    
    public Map<Integer, Integer> getCedulasDisponiveis() { 
    	return cedulasDisponiveis; 
    
    }
    public void setCedulasDisponiveis(Map<Integer, Integer> cedulasDisponiveis) { this.cedulasDisponiveis = cedulasDisponiveis; }
}
