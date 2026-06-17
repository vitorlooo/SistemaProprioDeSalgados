package com.sistema.coxinha.strategy;

import org.springframework.stereotype.Component;

@Component
public class PrecoPromocional implements CalculoPrecoStrategy {
    @Override 
    public Double calcular(Double base) { 
    	return base * 0.85; 
    	
    }
}
