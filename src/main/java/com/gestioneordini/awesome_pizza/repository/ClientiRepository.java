package com.gestioneordini.awesome_pizza.repository;

import com.gestioneordini.awesome_pizza.entities.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClientiRepository {

    List<Cliente> findAll();
    Cliente findByNome(String nome);
    Cliente findByNomeAndCodiceOrdine(String nome, String codiceOrdine);
    Optional<Cliente> findById(Integer id);
}
