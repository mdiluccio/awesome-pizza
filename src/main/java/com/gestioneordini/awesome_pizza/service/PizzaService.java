package com.gestioneordini.awesome_pizza.service;

import com.gestioneordini.awesome_pizza.service.dto.PizzaDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PizzaService {

    List<PizzaDTO> gePizze();
}
