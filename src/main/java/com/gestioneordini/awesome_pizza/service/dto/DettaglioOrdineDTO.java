package com.gestioneordini.awesome_pizza.service.dto;

import com.gestioneordini.awesome_pizza.entities.IngredienteExtra;

import java.math.BigDecimal;
import java.util.List;


public class DettaglioOrdineDTO {

    //private String cliente;
    private String pizza;
    private BigDecimal prezzo;
    private Integer quantita;
    private List<IngredienteExtraDTO> extra;

    public DettaglioOrdineDTO(String pizza, Integer quantita) {
       // this.cliente = cliente;
        this.pizza = pizza;
        this.quantita = quantita;
    }

    public DettaglioOrdineDTO() {}

    public String getPizza() {
        return pizza;
    }

    public void setPizza(String pizza) {
        this.pizza = pizza;
    }

    public BigDecimal getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    public Integer getQuantita() {
        return quantita;
    }

    public void setQuantita(Integer quantita) {
        this.quantita = quantita;
    }

    public List<IngredienteExtraDTO> getExtra() {
        return extra;
    }

    public void setExtra(List<IngredienteExtraDTO> extra) {
        this.extra = extra;
    }
}


