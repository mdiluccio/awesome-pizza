package com.gestioneordini.awesome_pizza.service;

import com.gestioneordini.awesome_pizza.entities.Cliente;
import com.gestioneordini.awesome_pizza.repository.jpa.SpringDataClientiRepository;
import com.gestioneordini.awesome_pizza.service.dto.ClienteDTO;
import com.gestioneordini.awesome_pizza.service.mapper.ClienteMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService{

    private final SpringDataClientiRepository springDataClientiRepository;
    private final ClienteMapper clienteMapper;

    @Autowired
    public ClienteServiceImpl(SpringDataClientiRepository springDataClientiRepository, ClienteMapper clienteMapper) {
        this.springDataClientiRepository = springDataClientiRepository;
        this.clienteMapper = clienteMapper;
    }

    public List<ClienteDTO> getClienti() {
        return clienteMapper.convertToDTOList(springDataClientiRepository.findAll());
    }

    public ClienteDTO getClienteByNome(String nome) {
        return clienteMapper.convertToDTO(springDataClientiRepository.findByNome(nome));
    }

    @Override
    public ClienteDTO getClienteById(Integer id) {
        Optional<Cliente> cliente = springDataClientiRepository.findById(id);
        if(!cliente.isPresent()){
            throw new EntityNotFoundException("Cliente non presente");
        }
        return clienteMapper.convertToDTO(cliente.get());
    }

    @Override
    public ClienteDTO getClienteByNomeAndCode(String nome, String codiceOrdine) {
        return clienteMapper.convertToDTO(springDataClientiRepository.findByNomeAndCodiceOrdine(nome,codiceOrdine));
    }
}
