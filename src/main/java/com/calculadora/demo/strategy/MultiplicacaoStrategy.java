package com.calculadora.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class MultiplicacaoStrategy implements IOperacaoStrategy{
    @Override
    public double calcular(double a, double b) {
        return a * b;
    }
}
