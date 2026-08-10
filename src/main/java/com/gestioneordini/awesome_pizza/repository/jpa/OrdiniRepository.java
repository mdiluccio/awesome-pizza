package com.gestioneordini.awesome_pizza.repository.jpa;

import com.gestioneordini.awesome_pizza.entities.Cliente;
import com.gestioneordini.awesome_pizza.entities.Ordine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrdiniRepository extends JpaRepository<Ordine, Integer> {

    List<Ordine> findByCodiceOrdineAndStatoOrdineOrderByDataOrdineAsc(String codiceOrdine,Ordine.StatoOrdine statoOrdine);
    List<Ordine> findByStatoOrdineOrderByDataOrdineAsc(Ordine.StatoOrdine statoOrdine);
    Ordine findByCodiceOrdine(String codiceOrdine);
    Optional<Ordine> findById(Integer id);
    Optional<Ordine> findByCliente(Cliente cliente);
    List<Ordine> findByStatoOrdine(Ordine.StatoOrdine statoOrdine);
    List<Ordine> findByCodiceOrdineAndStatoOrdine(String codiceOrdine, Ordine.StatoOrdine statoOrdine);
    List<Ordine> findByDataOrdineBefore(LocalDateTime dataLimite);
    void deleteByDataOrdineBefore(LocalDateTime dataLimite);
}
