package com.gestioneordini.awesome_pizza.service.dto;

import java.math.BigDecimal;
import java.util.List;

public class ClienteDTO {

    private String cliente;
    private List<DettaglioClienteOrdineDTO> ordini;




    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<DettaglioClienteOrdineDTO> getOrdini() {
        return ordini;
    }

    public void setOrdini(List<DettaglioClienteOrdineDTO> ordini) {
        this.ordini = ordini;
    }
}
