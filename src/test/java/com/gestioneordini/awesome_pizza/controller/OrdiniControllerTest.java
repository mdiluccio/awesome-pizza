package com.gestioneordini.awesome_pizza.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestioneordini.awesome_pizza.entities.Ordine;
import com.gestioneordini.awesome_pizza.repository.jpa.OrdiniRepository;
import com.gestioneordini.awesome_pizza.service.dto.DettaglioOrdineDTO;
import com.gestioneordini.awesome_pizza.service.dto.OrdineDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class OrdiniControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private OrdiniRepository ordineRepository;


    @Test
    @DisplayName("Assicura che l'ordine sia stato emesso")
    void shouldReturnCreatedOrder() throws Exception {
        //given
        OrdineDTO nuovoOrdine = new OrdineDTO();
        nuovoOrdine.setCliente("Mario Rossi");
        nuovoOrdine.setStatoOrdine(Ordine.StatoOrdine.DA_EVADERE);

        DettaglioOrdineDTO pizza1 = new DettaglioOrdineDTO();
        pizza1.setPizza("Margherita");
        pizza1.setPrezzo(new BigDecimal("5.00"));
        pizza1.setQuantita(2);
        nuovoOrdine.setDettaglioOrdine(List.of(pizza1));

        //when
        String requestBody = objectMapper.writeValueAsString(nuovoOrdine);

        //then
        RequestBuilder requestBuilder =  MockMvcRequestBuilders.post("/api/v1/awesome-pizza/nuovoOrdine")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(requestBody);

        mockMvc.perform(requestBuilder)
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Nuovo ordine emesso: ")));

    }

    @Test
    @DisplayName("Assicura se ho inserito l'ordine da effettuare, in caso contrario lancio 400 bad request")
    void shouldBadRequestWhenOrderListIsEmpty() throws Exception {

        String requestBody ="[]";

        //then
        RequestBuilder requestBuilder =  MockMvcRequestBuilders.post("/api/v1/awesome-pizza/nuovoOrdine")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(requestBody));

        mockMvc.perform(requestBuilder).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Assicura che l'ordine sia preso in carico")
    void shuoldTakeInCharge() throws Exception {
        OrdineDTO ordine = new OrdineDTO();
        ordine.setCodiceOrdine("MUGUQ96724");

        mockMvc.perform(put("/api/v1/awesome-pizza/gestisciOrdine/prendiInCarico/" +ordine.getCodiceOrdine()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Ordine " +ordine.getCodiceOrdine() + " preso in carico"));

    }

    @Test
    @DisplayName("Assicura che l'ordine sia completato")
    void shouldCompleteOrder() throws Exception {
        String codice = "UFJNT18026";
        OrdineDTO ordine = new OrdineDTO();
        ordine.setCodiceOrdine(codice);


        mockMvc.perform(put("/api/v1/awesome-pizza/gestisciOrdine/completaOrdine/" + codice))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Ordine " + codice + " completato"));
    }

    @Test
    @DisplayName("Assicura che l'ordine sia presente")
    void shoulOrderIsExists() throws Exception {
        String codice = "UFJNT18026";
        OrdineDTO ordine = new OrdineDTO();
        ordine.setCodiceOrdine(codice);

        RequestBuilder requestBuilder =  MockMvcRequestBuilders.get("/api/v1/awesome-pizza/ordini/" + codice)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);

        mockMvc.perform(requestBuilder).andExpect(status().isOk());
    }

    @Test
    @DisplayName("Assicura che l'ordine non sia presente")
    void shoulOrderNotExists() throws Exception {
        String codice = "VTYYY12345";
        OrdineDTO ordine = new OrdineDTO();
        ordine.setCodiceOrdine(codice);

        RequestBuilder requestBuilder =  MockMvcRequestBuilders.get("/api/v1/awesome-pizza/ordini/" + codice)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);

        mockMvc.perform(requestBuilder).andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Assicura che l'ordine sia presente")
    void shoulOrderExists() throws Exception {
        String codice = "VTYYY12345";
        OrdineDTO ordine = new OrdineDTO();
        ordine.setCodiceOrdine(codice);

        RequestBuilder requestBuilder =  MockMvcRequestBuilders.get("/api/v1/awesome-pizza/ordini/" + codice)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);

        mockMvc.perform(requestBuilder).andExpect(status().isOk()).andExpect(jsonPath("$.codiceOrdine").value(codice));
    }

    @Test
    @DisplayName("Assicura che non ci siano più ordini da prendere in carico")
    void shouldReturnOrderListToTakeInChargeIsEmpty() throws Exception {
        //given
        OrdineDTO ordine = new OrdineDTO();
        ordine.setStatoOrdine(Ordine.StatoOrdine.DA_EVADERE);
        List<OrdineDTO> listaOrdini = List.of(ordine);

        //then
        RequestBuilder requestBuilder =  MockMvcRequestBuilders.get("/api/v1/awesome-pizza/ordiniInCoda")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);

        mockMvc.perform(requestBuilder).andExpect(status().isNotFound()).andExpect(content().json("[]"));

    }




}
