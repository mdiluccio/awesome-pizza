package com.gestioneordini.awesome_pizza.controller;

import com.gestioneordini.awesome_pizza.service.ClienteServiceImpl;
import com.gestioneordini.awesome_pizza.service.dto.ClienteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/awesome-pizza")
public class ClienteController {

    private final ClienteServiceImpl clienteService;

    @Autowired
    public ClienteController(ClienteServiceImpl clienteService) {
        this.clienteService = clienteService;
    }


    @GetMapping("/clienti/{nome}/{codiceOrdine}")
    public ClienteDTO getClientiWithallOrdersByNameAndCode(@PathVariable("nome") String nome,
                                                           @PathVariable("codiceOrdine") String codiceOrdine){
        return clienteService.getClienteByNomeAndCode(nome,codiceOrdine);
    }


    @GetMapping("/clienti")
    public List<ClienteDTO> getClienti(){
        return clienteService.getClienti();
    }

    @GetMapping("/clienti/{id}")
    public ClienteDTO getClienteById(@PathVariable("id") Integer id){
        return clienteService.getClienteById(id);
    }

}
