package com.calculadora.demo.service;

import com.calculadora.demo.strategy.DivisaoStrategy;
import com.calculadora.demo.strategy.MultiplicacaoStrategy;
import com.calculadora.demo.strategy.SomaStrategy;
import com.calculadora.demo.strategy.SubtracaoStrategy;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    private SomaStrategy somaStrategy;
    private SubtracaoStrategy subtracaoStrategy;
    private MultiplicacaoStrategy multiplicacaoStrategy;
    private DivisaoStrategy divisaoStrategy;

    public CalculatorService(SomaStrategy somaStrategy, SubtracaoStrategy subtracaoStrategy, MultiplicacaoStrategy multiplicacaoStrategy, DivisaoStrategy divisaoStrategy) {
        this.somaStrategy = somaStrategy;
        this.subtracaoStrategy = subtracaoStrategy;
        this.multiplicacaoStrategy = multiplicacaoStrategy;
        this.divisaoStrategy = divisaoStrategy;
    }

    public SomaStrategy getSomaStrategy() {
        return somaStrategy;
    }

    public SubtracaoStrategy getSubtracaoStrategy() {
        return subtracaoStrategy;
    }

    public MultiplicacaoStrategy getMultiplicacaoStrategy() {
        return multiplicacaoStrategy;
    }

    public DivisaoStrategy getDivisaoStrategy() {
        return divisaoStrategy;
    }
}
