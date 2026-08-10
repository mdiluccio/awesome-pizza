package com.gestioneordini.awesome_pizza.repository.jpa;

import com.gestioneordini.awesome_pizza.entities.IngredienteExtra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredienteExtraRepository extends JpaRepository<IngredienteExtra, Integer> {
    IngredienteExtra findByNome(String nome);
}
