package com.gestioneordini.awesome_pizza.repository.jpa;

import com.gestioneordini.awesome_pizza.entities.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, Integer> {

    Pizza findByNome(String nomePizza);
}
