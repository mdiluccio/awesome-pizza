package com.gestioneordini.awesome_pizza.repository;

import com.gestioneordini.awesome_pizza.entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientiRepository extends JpaRepository<Cliente, Integer> {

    List<Cliente> findAll();
    Cliente findByNome(String nome);

    @Query("select distinct cli " +
            "from Cliente cli join fetch cli.ordini ord " +
            "where cli.nome= :nome ")
    Cliente findByNomeAndCodiceOrdine(@Param("nome") String nome, @Param("codiceOrdine") String codiceOrdine);

    Optional<Cliente> findById(Integer Id);
}
