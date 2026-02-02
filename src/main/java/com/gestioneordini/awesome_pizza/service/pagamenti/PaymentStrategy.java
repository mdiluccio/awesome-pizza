package com.gestioneordini.awesome_pizza.service.pagamenti;

import com.gestioneordini.awesome_pizza.entities.Pagamento;

// creo questa interfaccia per gestire tramite Strategy Pattern la tipologia di pagamento selezionata dall'utente
//QUESTO PATTERN CONSENTE DI MODIFICARE A RUNTIME L'IMPLEMENTAZIONE DI UN METODO in questo caso del metodo paga();
//quindi il comportamento che deve assumere invocandolo
public interface PaymentStrategy {

    String paga(Pagamento pagamento);
}
