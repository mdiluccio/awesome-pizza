package com.gestioneordini.awesome_pizza.controller;

import com.gestioneordini.awesome_pizza.service.PizzaServiceImpl;
import com.gestioneordini.awesome_pizza.service.dto.OrdineDTO;
import com.gestioneordini.awesome_pizza.service.dto.PizzaDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1/awesome-pizza")
public class PizzaController {

    private final PizzaServiceImpl pizzaService;

    @Autowired
    public PizzaController(PizzaServiceImpl pizzaService) {
        this.pizzaService = pizzaService;
    }

    @GetMapping("/pizze")
    public ResponseEntity<List<?>> getPizze(){
        try {
            List<PizzaDTO> pizze = pizzaService.gePizze();
            return ResponseEntity.ok(pizze);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }
    }
}
