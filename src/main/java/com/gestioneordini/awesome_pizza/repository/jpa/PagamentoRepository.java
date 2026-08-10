package com.gestioneordini.awesome_pizza.repository.jpa;

import com.gestioneordini.awesome_pizza.entities.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepository extends JpaRepository<Pagamento, Integer> {
    Pagamento findByMetodo(String metodoPagamento);

    Pagamento findByid(Integer id);
}
