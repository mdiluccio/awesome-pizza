package com.gestioneordini.awesome_pizza.service;

import com.gestioneordini.awesome_pizza.entities.Pagamento;
import com.gestioneordini.awesome_pizza.repository.OrdiniRepository;
import com.gestioneordini.awesome_pizza.repository.PagamentoRepository;
import com.gestioneordini.awesome_pizza.service.pagamenti.PaymentStrategy;
import com.gestioneordini.awesome_pizza.service.pagamenti.PaymentStrategyFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class PagamentiServiceImpl implements PagamentiService{


    private final PagamentoRepository pagamentoRepository;
    private final PaymentStrategyFactory paymentStrategyFactory;


    @Autowired
    public PagamentiServiceImpl(PagamentoRepository pagamentoRepository, PaymentStrategyFactory paymentStrategyFactory) {
        this.pagamentoRepository = pagamentoRepository;
        this.paymentStrategyFactory = paymentStrategyFactory;
    }

    @Override
    @Transactional // per aggiornare lo stato di un pagamento già esistente senza rifare il save.

    // Esiste gia quando ho creato l'ordine:
    public String pagamentoOrdine(Integer pagamentoId) {
        Pagamento pagamentoDaEffettuare = pagamentoRepository.findById(pagamentoId)
                .orElseThrow(()-> new IllegalArgumentException("Pagamento non trovato"));

        String metodoDiPagamentoOrdine = pagamentoDaEffettuare.getOrdine().getPagamento().getMetodo().toLowerCase();
        //qui Spring ha al suo interno i 3 oggetti della strategia di pagamento e sceglie quale utilizzare in base a quello che ho in fase di ordine
        //per poi implementare paga() specifico della strategia
        PaymentStrategy paymentStrategy = paymentStrategyFactory.getPaymentStrategy(metodoDiPagamentoOrdine);
        return paymentStrategy.paga(pagamentoDaEffettuare);
    }


}
