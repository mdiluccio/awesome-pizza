package com.gestioneordini.awesome_pizza.service.dto;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;


public class PizzaDTO {


    private Integer id;
    private String nome;
    private BigDecimal prezzo;

    public PizzaDTO(String nome, BigDecimal prezzo) {
        this.nome = nome;
        this.prezzo= prezzo;
    }
    public PizzaDTO() {
    }


    public Integer getId(){
        return id;
    }
    public String getNome() {
        return nome;
    }

    public void setId(Integer id){
        this.id = id;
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
