package com.gestioneordini.awesome_pizza.entities;

import jakarta.persistence.*;
import org.springframework.lang.NonNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity(name = "pagamenti")
public class Pagamento {

    public enum StatoPagamento {
        DA_PAGARE,
        PAGATO,
        FALLITO,
        IN_ATTESA
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String metodo;

    @Column(name = "stato")
    @NonNull
    @Enumerated(EnumType.STRING)
    private StatoPagamento statoPagamento;

    private BigDecimal importo;

    @Column(name = "data_pagamento")
    private LocalDateTime data;

    @OneToOne
    @JoinColumn(name = "id_ordine", unique = true)
    private Ordine ordine;

    public Pagamento() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public Ordine getOrdine() {
        return ordine;
    }

    public void setOrdine(Ordine ordine) {
        this.ordine = ordine;
    }

    @NonNull
    public StatoPagamento getStatoPagamento() {
        return statoPagamento;
    }

    public void setStatoPagamento(@NonNull StatoPagamento statoPagamento) {
        this.statoPagamento = statoPagamento;
    }

    public BigDecimal getImporto() {
        return importo;
    }

    public void setImporto(BigDecimal importo) {
        this.importo = importo;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }
}
