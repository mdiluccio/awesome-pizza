package com.gestioneordini.awesome_pizza.service.dto;

import com.gestioneordini.awesome_pizza.entities.Pagamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PagamentoDTO {

    private Integer ordineId;
    private BigDecimal importo;
    private String metodo;
    private String stato;
    private LocalDateTime dataPagamento;


    public Integer getOrdineId() {
        return ordineId;
    }

    public void setOrdineId(Integer ordineId) {
        this.ordineId = ordineId;
    }

    public BigDecimal getImporto() {
        return importo;
    }

    public void setImporto(BigDecimal importo) {
        this.importo = importo;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }
    public void setDataPagamento(LocalDateTime dataPagamento) {
        this.dataPagamento = dataPagamento;
    }


}
