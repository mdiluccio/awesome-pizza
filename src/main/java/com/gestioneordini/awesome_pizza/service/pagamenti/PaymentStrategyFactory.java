package com.gestioneordini.awesome_pizza.service.pagamenti;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class PaymentStrategyFactory {

    private Map<String, PaymentStrategy> metodiPagamento;

    //Spring crea un’istanza del bean PaymentStrategyFactory.
    // PagamentiServiceImpl chiede questa factory, Spring inietta la dipendenza (metodiPagamento).
    @Autowired
    public PaymentStrategyFactory(Map<String, PaymentStrategy> metodiPagamento) {
        this.metodiPagamento = metodiPagamento;
    }

    //in un bean Spring i metodi non dovrebbero essere static, se vuoi usare injection o accedere ai campi del bean.
    //Il metodo getPaymentStrategy usa i campi dell’istanza, quindi tutto funziona.
    public PaymentStrategy getPaymentStrategy(String metodoPagamento) {
        PaymentStrategy paymentStrategy = metodiPagamento.get(metodoPagamento);
        if (paymentStrategy == null){
            throw new IllegalArgumentException("Metodo di pagamento " + metodoPagamento + " non trovato");
        }
        return paymentStrategy;
    }
}
