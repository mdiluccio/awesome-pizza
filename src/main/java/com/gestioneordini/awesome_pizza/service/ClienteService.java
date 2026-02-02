package com.gestioneordini.awesome_pizza.service;

import com.gestioneordini.awesome_pizza.service.dto.ClienteDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ClienteService {

    List<ClienteDTO> getClienti();
    ClienteDTO getClienteByNome(String name);

    ClienteDTO getClienteById(Integer Id);
}
