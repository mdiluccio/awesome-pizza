package com.gestioneordini.awesome_pizza.service;

import com.gestioneordini.awesome_pizza.repository.jpa.PizzaRepository;
import com.gestioneordini.awesome_pizza.service.dto.PizzaDTO;
import com.gestioneordini.awesome_pizza.service.mapper.PizzaMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PizzaServiceImpl implements PizzaService {

    private final PizzaRepository pizzaRepository;

    private  final PizzaMapper pizzaMapper;

    public PizzaServiceImpl(PizzaRepository pizzaRepository, PizzaMapper pizzaMapper) {
        this.pizzaRepository = pizzaRepository;
        this.pizzaMapper = pizzaMapper;
    }

    @Override
    public List<PizzaDTO> gePizze() {
        return pizzaMapper.convertToDTOList(pizzaRepository.findAll());
    }
}
