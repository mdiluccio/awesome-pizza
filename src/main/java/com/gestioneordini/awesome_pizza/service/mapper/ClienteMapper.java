package com.gestioneordini.awesome_pizza.service.mapper;

import com.gestioneordini.awesome_pizza.entities.Cliente;
import com.gestioneordini.awesome_pizza.entities.Ordine;
import com.gestioneordini.awesome_pizza.entities.OrdinePizza;
import com.gestioneordini.awesome_pizza.service.dto.ClienteDTO;
import com.gestioneordini.awesome_pizza.service.dto.DettaglioClienteOrdineDTO;
import com.gestioneordini.awesome_pizza.service.dto.DettaglioOrdineDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class ClienteMapper {


    public List<ClienteDTO> convertToDTOList (List<Cliente> clienti) {
        List<ClienteDTO> listaClientiDto = new ArrayList<>();

        if(clienti.isEmpty()){
            throw new EntityNotFoundException("Nessun cliente presente");
        }
        for(Cliente cliente: clienti){

            ClienteDTO clienteDTO = new ClienteDTO();
            clienteDTO.setCliente(cliente.getNome());

            List<DettaglioClienteOrdineDTO> listaOrdiniDTO = new ArrayList<>();

            for(Ordine ordine: cliente.getOrdini()){
                //inserisco il dettaglio dell'ordine
                for(OrdinePizza ordinePizza: ordine.getPizze()){

                    DettaglioClienteOrdineDTO ordineDto = new DettaglioClienteOrdineDTO();
                    ordineDto.setCodiceOrdine(ordinePizza.getOrdine().getCodiceOrdine());
                    ordineDto.setStatoOrdine(ordinePizza.getOrdine().getStatoOrdine().toString());
                    ordineDto.setDataOrdine(ordinePizza.getOrdine().getDataOrdine());
                    ordineDto.setPizza(ordinePizza.getPizza().getNome());
                    ordineDto.setPrezzo(ordinePizza.getPizza().getPrezzo());
                    ordineDto.setQuantita(ordinePizza.getQuantita());

                    listaOrdiniDTO.add(ordineDto);
                }
            }
            clienteDTO.setOrdini(listaOrdiniDTO);
            listaClientiDto.add(clienteDTO);
        }
        return listaClientiDto;
    }

    public ClienteDTO convertToDTO(Cliente cliente) {
        ClienteDTO clienteDTO = new ClienteDTO();
        if(cliente == null){
            throw new EntityNotFoundException("Nessun cliente presente");
        }

        clienteDTO.setCliente(cliente.getNome());

        List<DettaglioClienteOrdineDTO> listaOrdiniDTO = new ArrayList<>();

        for(Ordine ordine: cliente.getOrdini()){
            //inserisco il dettaglio dell'ordine
            for(OrdinePizza ordinePizza: ordine.getPizze()){
                DettaglioClienteOrdineDTO ordineDto = new DettaglioClienteOrdineDTO();
                List<DettaglioOrdineDTO> pizze = new ArrayList<>();
                ordineDto.setCodiceOrdine(ordinePizza.getOrdine().getCodiceOrdine());
                ordineDto.setStatoOrdine(ordinePizza.getOrdine().getStatoOrdine().toString());
                ordineDto.setDataOrdine(ordinePizza.getOrdine().getDataOrdine());
                ordineDto.setPizza(ordinePizza.getPizza().getNome());
                ordineDto.setPrezzo(ordinePizza.getPizza().getPrezzo());
                ordineDto.setQuantita(ordinePizza.getQuantita());

                listaOrdiniDTO.add(ordineDto);
            }
        }
        clienteDTO.setOrdini(listaOrdiniDTO);
        return clienteDTO;
    }
}
