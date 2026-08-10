package com.gestioneordini.awesome_pizza.repository.jpa;

import com.gestioneordini.awesome_pizza.entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringDataClientiRepository extends JpaRepository<Cliente, Integer> {

    Cliente findByNome(String nome);

    @Query("select distinct cli " +
            "from Cliente cli join fetch cli.ordini ord " +
            "where cli.nome= :nome ")
    Cliente findByNomeAndCodiceOrdine(@Param("nome") String nome, @Param("codiceOrdine") String codiceOrdine);

    Optional<Cliente> findById(Integer Id);
}
