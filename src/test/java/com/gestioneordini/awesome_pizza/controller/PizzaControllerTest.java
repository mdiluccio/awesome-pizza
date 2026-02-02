package com.gestioneordini.awesome_pizza.controller;

import com.gestioneordini.awesome_pizza.repository.PizzaRepository;
import com.gestioneordini.awesome_pizza.service.PizzaServiceImpl;
import com.gestioneordini.awesome_pizza.service.dto.ClienteDTO;
import com.gestioneordini.awesome_pizza.service.dto.PizzaDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class PizzaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PizzaRepository pizzaRepository;


    @Test
    @DisplayName("Assicura che le pizze ordinate esistano")
    void shouldExistingCustomer() throws Exception {
        List<PizzaDTO> pizze = List.of
                (
                new PizzaDTO("Margherita", BigDecimal.valueOf(5.00)),
                new PizzaDTO("Diavola",BigDecimal.valueOf(6.50))
                );

        RequestBuilder requestBuilder =  MockMvcRequestBuilders.get("/api/v1/awesome-pizza/pizze")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);

        mockMvc.perform(requestBuilder).andExpect(status().isOk());
    }

}
