package com.gestioneordini.awesome_pizza.service.mapper;

import com.gestioneordini.awesome_pizza.entities.*;
import com.gestioneordini.awesome_pizza.repository.ClientiRepository;
import com.gestioneordini.awesome_pizza.repository.jpa.*;
import com.gestioneordini.awesome_pizza.service.dto.DettaglioOrdineDTO;
import com.gestioneordini.awesome_pizza.service.dto.IngredienteExtraDTO;
import com.gestioneordini.awesome_pizza.service.dto.OrdineDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Component
public class OrdineMapper {

    private final OrdiniRepository ordiniRepository;
    private final ClientiRepository clientiRepository;
    private final PizzaRepository pizzaRepository;
    private final OrdinePizzaRepository ordinePizzaRepository;
    private final PagamentoRepository pagamentoRepository;
    private final IngredienteExtraRepository ingredienteExtraRepository;


    public OrdineMapper(OrdiniRepository ordiniRepository,
                        ClientiRepository clientiRepository,
                        PizzaRepository pizzaRepository,
                        OrdinePizzaRepository ordinePizzaRepository,
                        PagamentoRepository pagamentoRepository,IngredienteExtraRepository ingredienteExtraRepository ) {
        this.ordiniRepository = ordiniRepository;
        this.clientiRepository = clientiRepository;
        this.pizzaRepository = pizzaRepository;
        this.ordinePizzaRepository = ordinePizzaRepository;
        this.pagamentoRepository = pagamentoRepository;
        this.ingredienteExtraRepository = ingredienteExtraRepository;
    }


    public OrdineDTO entityToDTO(Ordine ordine){
        OrdineDTO ordineDto = new OrdineDTO();

        ordineDto.setCodiceOrdine(ordine.getCodiceOrdine());
        ordineDto.setDataOrdine(ordine.getDataOrdine());
        ordineDto.setStatoOrdine(ordine.getStatoOrdine());
        ordineDto.setCliente(ordine.getCliente().getNome());
        ordineDto.setClienteId(ordine.getCliente().getId());



        List<DettaglioOrdineDTO> listaDettaglio = new ArrayList<>();
        for(OrdinePizza ordinePizza : ordine.getPizze()){

            DettaglioOrdineDTO dettaglioDto = new DettaglioOrdineDTO();

            //dettaglioDto.setCliente(ordinePizza.getOrdine().getCliente().getNome());
            dettaglioDto.setPizza(ordinePizza.getPizza().getNome());
            dettaglioDto.setQuantita(ordinePizza.getQuantita());
            dettaglioDto.setPrezzo(ordinePizza.getPizza().getPrezzo());
            List<IngredienteExtraDTO> extraDTOs = new ArrayList<>();

            for(OrdinePizzaIngredienteExtra ordinePizzaIngredienteExtra: ordinePizza.getIngredientiExtra()){
                IngredienteExtraDTO ingredienteExtraDTO = new IngredienteExtraDTO();
                ingredienteExtraDTO.setNome(ordinePizzaIngredienteExtra.getIngredienteExtra().getNome());
                ingredienteExtraDTO.setPrezzo(ordinePizzaIngredienteExtra.getIngredienteExtra().getPrezzo());
                extraDTOs.add(ingredienteExtraDTO);
                dettaglioDto.setExtra(extraDTOs);
            }

            listaDettaglio.add(dettaglioDto);
            ordineDto.setTotale(ordine.getTotale());
        }

        ordineDto.setDettaglioOrdine(listaDettaglio);

        return ordineDto;
    }




    public List<OrdineDTO> entityToDTOList(List<Ordine> ordini){
        List<OrdineDTO> listaOrdineDto = new ArrayList<>();

        for(Ordine ordine: ordini){
            OrdineDTO ordineDto = new OrdineDTO();
            ordineDto.setCodiceOrdine(ordine.getCodiceOrdine());
            ordineDto.setDataOrdine(ordine.getDataOrdine());
            ordineDto.setStatoOrdine(ordine.getStatoOrdine());
            ordineDto.setCliente(ordine.getCliente().getNome());

            List<DettaglioOrdineDTO> listaDettaglioDto = new ArrayList<>();
            BigDecimal totaleOrdine = BigDecimal.ZERO;
            for(OrdinePizza pizzaOrdinata : ordine.getPizze()){
                DettaglioOrdineDTO dettaglioDto = new DettaglioOrdineDTO();
                //dettaglioDto.setCliente(pizzaOrdinata.getOrdine().getCliente().getNome());
                dettaglioDto.setPizza(pizzaOrdinata.getPizza().getNome());
                dettaglioDto.setQuantita(pizzaOrdinata.getQuantita());
                dettaglioDto.setPrezzo(pizzaOrdinata.getPizza().getPrezzo());
                listaDettaglioDto.add(dettaglioDto);

                BigDecimal subtotale = dettaglioDto.getPrezzo().multiply(BigDecimal.valueOf(dettaglioDto.getQuantita()));
                totaleOrdine = totaleOrdine.add(subtotale);
            }

            ordineDto.setTotale(totaleOrdine);
            ordineDto.setDettaglioOrdine(listaDettaglioDto);
            listaOrdineDto.add(ordineDto);
        }
        return listaOrdineDto;
    }



    public List<Ordine> dtoToEntityList(List<OrdineDTO> ordiniDto) {
        List<Ordine> listaOrdini = new ArrayList<>();

        for(OrdineDTO ordineDto: ordiniDto ){
            Ordine ordine = new Ordine();
            ordine.setCodiceOrdine(ordineDto.getCodiceOrdine());
            ordine.setDataOrdine(LocalDateTime.now());

            Cliente cliente = clientiRepository.findByNome(ordineDto.getCliente());
            ordine.setCliente(cliente);

            final List<OrdinePizza> dettagliOrdine = new ArrayList<>();
            for (DettaglioOrdineDTO dettaglioOrdineDTO: ordineDto.getDettaglioOrdine()){
                OrdinePizza ordinePizza = new OrdinePizza();
                ordinePizza.setOrdine(ordine);

                Pizza pizza = pizzaRepository.findByNome(dettaglioOrdineDTO.getPizza());
                ordinePizza.setPizza(pizza);

                ordinePizza.setQuantita(dettaglioOrdineDTO.getQuantita());
                dettagliOrdine.add(ordinePizza);

            }
            ordine.setPizze(dettagliOrdine);
            listaOrdini.add(ordine);
        }

        return listaOrdini;
    }

    public Ordine dtoToEntity(OrdineDTO ordineDto) {
        Ordine ordine = new Ordine();
        ordine.setCodiceOrdine(ordineDto.getCodiceOrdine());
        ordine.setDataOrdine(ordineDto.getDataOrdine());
        ordine.setPagamento(pagamentoRepository.findByMetodo(ordineDto.getMetodoPagamento()));

        Cliente cliente = clientiRepository.findByNome(ordineDto.getCliente());
        ordine.setCliente(cliente);

        final List<OrdinePizza> ordiniPizza = new ArrayList<>();
        for (DettaglioOrdineDTO dettaglioOrdineDTO: ordineDto.getDettaglioOrdine()){

            OrdinePizza ordinePizza = new OrdinePizza();
            ordinePizza.setOrdine(ordine);
            Pizza pizza = pizzaRepository.findByNome(dettaglioOrdineDTO.getPizza());

            ordinePizza.setPizza(pizza);
            ordinePizza.setQuantita(dettaglioOrdineDTO.getQuantita());


            List<OrdinePizzaIngredienteExtra> ordiniPizzaIngredienteExtra = new ArrayList<>();
            for(IngredienteExtraDTO ingredienteExtraDTO: dettaglioOrdineDTO.getExtra()){

                IngredienteExtra ingredienteExtra = ingredienteExtraRepository.findByNome(ingredienteExtraDTO.getNome());
                if (ingredienteExtra == null) {
                    throw new EntityNotFoundException("Ingrediente extra " + ingredienteExtraDTO.getNome() + " non trovato");
                }
                OrdinePizzaIngredienteExtra ordinePizzaIngredienteExtra = new OrdinePizzaIngredienteExtra();
                ordinePizzaIngredienteExtra.setOrdinePizza(ordinePizza);
                ordinePizzaIngredienteExtra.setIngredienteExtra(ingredienteExtra);

                ordiniPizzaIngredienteExtra.add(ordinePizzaIngredienteExtra);

            }
            ordinePizza.setIngredientiExtra(ordiniPizzaIngredienteExtra);
            ordiniPizza.add(ordinePizza);
        }
        ordine.setPizze(ordiniPizza);
        return ordine;
    }

    /*public OrdineArchivio dtoToArchivio(OrdineDTO ordineDTO) {
        OrdineArchivio archivio = new OrdineArchivio();
        Ordine ordineEntity = dtoToEntity(ordineDTO);

        archivio.setId(ordineEntity.getId());
        archivio.setCodiceOrdine(ordineEntity.getCodiceOrdine());
        archivio.setCliente(ordineEntity.getCliente());
        archivio.setDataOrdine(ordineEntity.getDataOrdine());
        archivio.setStatoOrdine(ordineEntity.getStatoOrdine());
        archivio.setPizze(ordineEntity.getPizze());
        archivio.setTotale(ordineEntity.getTotale());
        archivio.setPagamento(ordineEntity.getPagamento());

        return archivio;
    }*/
}
