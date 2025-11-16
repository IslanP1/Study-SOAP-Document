package com.calculadora.demo.endpoint;

import com.calculadora.calculadora.*;
import com.calculadora.demo.service.CalculatorService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class CalculadoraEndpoint {
    private static final String NAMESPACE = "http://calculadora.com/calculadora";

    private CalculatorService calculatorService;

    public CalculadoraEndpoint(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "SomarRequest")
    @ResponsePayload
    public SomarResponse somar(@RequestPayload SomarRequest request) {
        SomarResponse response = new SomarResponse();
        response.setResultado(
                calculatorService.getSomaStrategy().calcular(
                        request.getA(),
                        request.getB()
                )
        );
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "SubtrairRequest")
    @ResponsePayload
    public SubtrairResponse subtrair(@RequestPayload SubtrairRequest request) {
        SubtrairResponse response = new SubtrairResponse();
        response.setResultado(
                calculatorService.getSubtracaoStrategy().calcular(
                        request.getA(),
                        request.getB()
                )
        );
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "MultiplicarRequest")
    @ResponsePayload
    public MultiplicarResponse multiplicar(@RequestPayload MultiplicarRequest request) {
        MultiplicarResponse response = new MultiplicarResponse();
        response.setResultado(
                calculatorService.getMultiplicacaoStrategy().calcular(
                        request.getA(),
                        request.getB()
                )
        );
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "DividirRequest")
    @ResponsePayload
    public DividirResponse dividir(@RequestPayload DividirRequest request) {
        DividirResponse response = new DividirResponse();
        response.setResultado(
                calculatorService.getDivisaoStrategy().calcular(
                        request.getA(),
                        request.getB()
                )
        );
        return response;
    }
}
