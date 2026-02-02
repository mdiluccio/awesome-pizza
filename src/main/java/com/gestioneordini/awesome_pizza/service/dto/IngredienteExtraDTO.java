package com.gestioneordini.awesome_pizza.service.dto;

import java.math.BigDecimal;

public class IngredienteExtraDTO {

    private String nome;
    private BigDecimal prezzo;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }
}
