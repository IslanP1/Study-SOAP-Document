package com.calculadora.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class DivisaoStrategy implements IOperacaoStrategy{
    @Override
    public double calcular(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por 0 não é permitido!");
        }
        return a / b;
    }
}
