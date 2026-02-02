package com.gestioneordini.awesome_pizza.service.mapper;

import com.gestioneordini.awesome_pizza.entities.Cliente;
import com.gestioneordini.awesome_pizza.entities.Pizza;
import com.gestioneordini.awesome_pizza.repository.PizzaRepository;
import com.gestioneordini.awesome_pizza.service.dto.ClienteDTO;
import com.gestioneordini.awesome_pizza.service.dto.PizzaDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PizzaMapper {

    public List<PizzaDTO> convertToDTOList (List<Pizza> pizze) {
        List<PizzaDTO> pizzeDto = new ArrayList<>();

        for(Pizza pizza: pizze){
            PizzaDTO pizzaDTO = new PizzaDTO();
            pizzaDTO.setId(pizza.getId());
            pizzaDTO.setNome(pizza.getNome());
            pizzaDTO.setPrezzo(pizza.getPrezzo());
            pizzeDto.add(pizzaDTO);
        }
        return pizzeDto;
    }
}
