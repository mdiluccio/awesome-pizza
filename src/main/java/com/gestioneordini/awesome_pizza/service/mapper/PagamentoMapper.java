package com.gestioneordini.awesome_pizza.service.mapper;

import com.gestioneordini.awesome_pizza.entities.Pagamento;
import com.gestioneordini.awesome_pizza.service.dto.PagamentoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


import java.util.function.Function;
@Mapper(componentModel = "spring")
public interface PagamentoMapper {

    @Mapping(source= "ordine.id", target = "ordineId")
    PagamentoDTO toDto(Pagamento pagamento);

    @Mapping(source = "ordineId", target = "ordine.id")
    Pagamento toEntity(PagamentoDTO pagamentoDTO);


}
