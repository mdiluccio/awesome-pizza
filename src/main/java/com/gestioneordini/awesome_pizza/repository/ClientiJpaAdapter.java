package com.gestioneordini.awesome_pizza.repository;

import com.gestioneordini.awesome_pizza.entities.Cliente;
import com.gestioneordini.awesome_pizza.repository.jpa.SpringDataClientiRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Primary // default spring crea questo bean perchè sia ClientiJpaAdapter che MongoDBAdapter sono dei tipo ClientiRepository (ambiguità)
public class ClientiJpaAdapter implements ClientiRepository {

    private final SpringDataClientiRepository springDataClientiRepository;

    public ClientiJpaAdapter(SpringDataClientiRepository springDataClientiRepository){
        this.springDataClientiRepository = springDataClientiRepository;
    }
    @Override
    public List<Cliente> findAll() {
        return springDataClientiRepository.findAll();
    }

    @Override
    public Cliente findByNome(String nome) {
        return springDataClientiRepository.findByNome(nome);
    }

    @Override
    public Cliente findByNomeAndCodiceOrdine(String nome, String codiceOrdine) {
        return springDataClientiRepository.findByNomeAndCodiceOrdine(nome, codiceOrdine);
    }

    @Override
    public Optional<Cliente> findById(Integer id) {
        return springDataClientiRepository.findById(id);
    }
}
