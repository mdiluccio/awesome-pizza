package com.gestioneordini.awesome_pizza.service;

import org.springframework.stereotype.Service;

@Service
public interface PagamentiService {

    String pagamentoOrdine(Integer pagamentoId);
}
