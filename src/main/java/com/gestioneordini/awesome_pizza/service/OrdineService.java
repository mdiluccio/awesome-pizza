package com.gestioneordini.awesome_pizza.service;

import com.gestioneordini.awesome_pizza.entities.Ordine;
import com.gestioneordini.awesome_pizza.entities.Pagamento;
import com.gestioneordini.awesome_pizza.service.dto.DettaglioOrdineDTO;
import com.gestioneordini.awesome_pizza.service.dto.IngredienteExtraDTO;
import com.gestioneordini.awesome_pizza.service.dto.OrdineDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public interface OrdineService {

    List<String> nuoviOrdini(List<OrdineDTO> richiesta);
    //String nuovoOrdine2(OrdineDTO richiesta);
    String nuovoOrdine(OrdineDTO richiesta);
    List<OrdineDTO> getOrdiniInCoda();
    OrdineDTO prendiInCaricoOrdine(String codiceOrdine);
    OrdineDTO completaOrdine(String codiceOrdine);
    List<OrdineDTO> getOrdini();
    OrdineDTO getOrdiniByCodice(String codice);
    //void setPagamentoEntity(Pagamento pagamento, Ordine ordine, String metodoPagamento);
    BigDecimal calcolaTotaleordine(OrdineDTO ordine, DettaglioOrdineDTO dettaglioOrdine, IngredienteExtraDTO ingredienteExtraDTO);
    //PagamentoDTO creaPagamento(String codiceOrdine, PagamentoDTO dto);
   // void archivioOrdini();
}
