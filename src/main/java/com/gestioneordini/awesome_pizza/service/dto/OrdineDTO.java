package com.gestioneordini.awesome_pizza.service.dto;

import com.gestioneordini.awesome_pizza.entities.Ordine;
import com.gestioneordini.awesome_pizza.entities.Pagamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrdineDTO {

    private String codiceOrdine;
    private Integer clienteId;
    private String cliente;
    private Ordine.StatoOrdine statoOrdine;
    private LocalDateTime dataOrdine;
    private String metodoPagamento;
    private List<DettaglioOrdineDTO> dettaglioOrdine;
    private BigDecimal totale;

    public OrdineDTO() {
    }

    public String getCodiceOrdine() {
        return codiceOrdine;
    }

    public void setCodiceOrdine(String codiceOrdine) {
        this.codiceOrdine = codiceOrdine;
    }

    public Ordine.StatoOrdine getStatoOrdine() {
        return statoOrdine;
    }

    public void setStatoOrdine(Ordine.StatoOrdine statoOrdine) {
        this.statoOrdine = statoOrdine;
    }

    public LocalDateTime getDataOrdine() {
        return dataOrdine;
    }

    public void setDataOrdine(LocalDateTime dataOrdine) {
        this.dataOrdine = dataOrdine;
    }


    public List<DettaglioOrdineDTO> getDettaglioOrdine() {
        return dettaglioOrdine;
    }

    public void setDettaglioOrdine(List<DettaglioOrdineDTO> dettaglioOrdine) {
        this.dettaglioOrdine = dettaglioOrdine;
    }

    public BigDecimal getTotale() {
        return totale;
    }

    public void setTotale(BigDecimal totale) {
        this.totale = totale;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Integer getClienteId() {
        return clienteId;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public String getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }
}
