package com.gestioneordini.awesome_pizza.service;

import com.gestioneordini.awesome_pizza.entities.Cliente;
import com.gestioneordini.awesome_pizza.repository.ClientiRepository;
import com.gestioneordini.awesome_pizza.service.dto.ClienteDTO;
import com.gestioneordini.awesome_pizza.service.mapper.ClienteMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService{

    private final ClientiRepository clientiRepository;
    private final ClienteMapper clienteMapper;

    @Autowired
    public ClienteServiceImpl(ClientiRepository clientiRepository, ClienteMapper clienteMapper) {
        this.clientiRepository = clientiRepository;
        this.clienteMapper = clienteMapper;
    }

    public List<ClienteDTO> getClienti() {
        return clienteMapper.convertToDTOList(clientiRepository.findAll());
    }

    public ClienteDTO getClienteByNome(String nome) {
        return clienteMapper.convertToDTO(clientiRepository.findByNome(nome));
    }

    @Override
    public ClienteDTO getClienteById(Integer id) {
        Optional<Cliente> cliente = clientiRepository.findById(id);
        if(!cliente.isPresent()){
            throw new EntityNotFoundException("Cliente non presente");
        }
        return clienteMapper.convertToDTO(cliente.get());
    }

    public ClienteDTO getClienteByNomeAndCode(String nome, String codiceOrdine) {
        return clienteMapper.convertToDTO(clientiRepository.findByNomeAndCodiceOrdine(nome,codiceOrdine));
    }
}
