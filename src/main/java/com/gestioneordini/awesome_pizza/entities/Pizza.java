package com.gestioneordini.awesome_pizza.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "pizze")
public class Pizza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String note;
    private BigDecimal prezzo;

    public Pizza(String nome, BigDecimal prezzo) {
        this.nome = nome;
        this.prezzo = prezzo;
    }

    public Pizza(String nomePizza) {
        this.nome = nomePizza;

    }

    public Pizza() {}


    public String getNome() {
        return nome;
    }

    public void setNome(String nomePizza) {
        this.nome = nomePizza;
    }

    public BigDecimal  getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(BigDecimal  prezzo) {
        this.prezzo = prezzo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
