package com.gestioneordini.awesome_pizza.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestioneordini.awesome_pizza.repository.ClientiRepository;
import com.gestioneordini.awesome_pizza.service.ClienteServiceImpl;
import com.gestioneordini.awesome_pizza.service.dto.ClienteDTO;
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

import static java.nio.file.Paths.get;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ClientiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ClientiRepository clientiRepository;


    @Test
    @DisplayName("Assicura che il cliente esista")
    void shouldExistingCustomer() throws Exception {
        String nome = "Mario Rossi";
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setCliente(nome);


        RequestBuilder requestBuilder =  MockMvcRequestBuilders.get("/api/v1/awesome-pizza/clienti/{nome}", nome)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);

        mockMvc.perform(requestBuilder).andExpect(status().isOk());
    }
}
