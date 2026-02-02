package com.gestioneordini.awesome_pizza.service.pagamenti;

import com.gestioneordini.awesome_pizza.entities.Pagamento;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component("carta")
public class CreditCardPayment implements PaymentStrategy {

    @Override
    public String paga(Pagamento pagamento) {
        pagamento.setStatoPagamento(Pagamento.StatoPagamento.PAGATO);
        return "Pagamento con carta di credito avvenuto per l'ordine " + pagamento.getOrdine().getId();

    }
}
