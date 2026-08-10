package com.gestioneordini.awesome_pizza.repository.jpa;

import com.gestioneordini.awesome_pizza.entities.OrdinePizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdinePizzaRepository extends JpaRepository<OrdinePizza, Integer> {
}
