package com.gestioneordini.awesome_pizza.service;

import com.gestioneordini.awesome_pizza.entities.*;
import com.gestioneordini.awesome_pizza.repository.ClientiRepository;
import com.gestioneordini.awesome_pizza.repository.jpa.*;
import com.gestioneordini.awesome_pizza.service.dto.DettaglioOrdineDTO;
import com.gestioneordini.awesome_pizza.service.dto.IngredienteExtraDTO;
import com.gestioneordini.awesome_pizza.service.dto.OrdineDTO;
//import com.gestioneordini.awesome_pizza.service.mapper.ArchivioOrdiniMapper;
import com.gestioneordini.awesome_pizza.service.mapper.OrdineMapper;
import com.gestioneordini.awesome_pizza.service.mapper.PagamentoMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class OrdineServiceImpl implements OrdineService {

    private final OrdiniRepository ordiniRepository;
    private final ClientiRepository clientiRepository;
    private final PizzaRepository pizzaRepository;
    private final OrdinePizzaRepository ordinePizzaRepository;
    private  final IngredienteExtraRepository ingredienteExtraRepository;
    private final  PagamentoRepository pagamentoRepository;
   // private final OrdineArchivioRepository archivioOrdiniRepository;
    private final OrdineMapper ordineMapper;
    private final PagamentoMapper pagamentoMapper;

    private final int codiceOrdineLength;

    //private final ArchivioOrdiniMapper archivioOrdiniMapper;


    @Autowired
    public OrdineServiceImpl(
            OrdiniRepository ordiniRepository,
            ClientiRepository clientiRepository,
            PizzaRepository pizzaRepository,
            OrdinePizzaRepository ordinePizzaRepository,
            IngredienteExtraRepository ingredienteExtraRepository,
            PagamentoRepository pagamentoRepository,
            //OrdineArchivioRepository archivioOrdiniRepository,
            OrdineMapper ordineMapper,
            PagamentoMapper pagamentoMapper,
            @Value("${awesome-pizza.codice-ordine.length:10}") int codiceOrdineLength
    ) {
        this.ordiniRepository = ordiniRepository;
        this.clientiRepository = clientiRepository;
        this.pizzaRepository = pizzaRepository;
        this.ordinePizzaRepository = ordinePizzaRepository;
        this.ingredienteExtraRepository = ingredienteExtraRepository;
        this.pagamentoRepository = pagamentoRepository;
        //this.archivioOrdiniRepository = archivioOrdiniRepository;
        this.ordineMapper = ordineMapper;
        this.pagamentoMapper = pagamentoMapper;
        this.codiceOrdineLength = codiceOrdineLength;
        //this.archivioOrdiniMapper = archivioOrdiniMapper;
    }

    public String generaCodice (){
        Random random = new Random();
        final String CARATTERI = "ABCDEFGHILMNOPQRSTYKZJWUXV";
        final String NUMERI = "0123456789";
        StringBuilder codice = new StringBuilder(codiceOrdineLength);
        for(int i =0; i<codiceOrdineLength/2; i++){
            int index = random.nextInt(CARATTERI.length());
            codice.append(CARATTERI.charAt(index));
        }
        for(int i =0; i<codiceOrdineLength/2; i++){
            codice.append(random.nextInt(NUMERI.length()));
        }
        return codice.toString();
    }

   /* @Override
    @Transactional
    public List<OrdineDTO> nuovoOrdine(List<OrdineDTO> richiestaOrdine) {
        List<Ordine> listaOrdini = new ArrayList<>();
        if(richiestaOrdine.isEmpty()){
            throw new IllegalArgumentException("Attenzione! Non ci sono ordini in lista");
        }
        for(OrdineDTO richiesta: richiestaOrdine){
            Ordine ordine = new Ordine();
            ordine.setCodiceOrdine(generaCodice());
            ordine.setDataOrdine(LocalDateTime.now());

            Optional<Cliente> cliente = clientiRepository.findById(richiesta.getClienteId());
            if(cliente.isEmpty()){
                throw new EntityNotFoundException("Cliente " + richiesta.getCliente() + " non trovato: " );
            }

            ordine.setCliente(cliente.get());
            //salvo l'ordine per avere id_ordine da settare in OrdinePizza
            ordine = ordiniRepository.save(ordine);

            final List<OrdinePizza> dettagliOrdine = new ArrayList<>();
            for (DettaglioOrdineDTO dettaglioOrdineDTO: richiesta.getDettaglioOrdine()){
                OrdinePizza ordinePizza = new OrdinePizza();
                ordinePizza.setOrdine(ordine);
                Pizza pizza = pizzaRepository.findByNome(dettaglioOrdineDTO.getPizza());
                if(pizza ==null){
                    throw new EntityNotFoundException("Pizza " + dettaglioOrdineDTO.getPizza() + " non trovata");
                }
                ordinePizza.setPizza(pizza);
                ordinePizza.setQuantita(dettaglioOrdineDTO.getQuantita());
                //salvo il dettaglio dell'ordine
                dettagliOrdine.add(ordinePizza);
                ordinePizzaRepository.saveAll(dettagliOrdine);
            }
            ordine.setPizze(dettagliOrdine);
            listaOrdini.add(ordine);
        }

        return ordineMapper.entityToDTOList(listaOrdini);
    }

    /*@Override
    @Transactional
    public String nuovoOrdine2(OrdineDTO nuovoOrdineDTO) {
        if(nuovoOrdineDTO == null){
            throw new IllegalArgumentException("Attenzione! Non ci sono ordini in lista");
        }
        Ordine nuovoOrdineEntity = new Ordine();

        nuovoOrdineEntity.setCodiceOrdine(generaCodice());
        nuovoOrdineEntity.setDataOrdine(LocalDateTime.now());
        Optional<Cliente> cliente = clientiRepository.findById(nuovoOrdineDTO.getClienteId());
        if(cliente.isEmpty()){
            throw new EntityNotFoundException("Cliente " + nuovoOrdineDTO.getCliente() + " non trovato: " );
        }
        nuovoOrdineEntity.setCliente(cliente.get());
        //salvo l'ordine qui per avere id ordine da settare in OrdinePizza
       
       // ordiniRepository.save(nuovoOrdineEntity);

        //inizializzo l'array dettaglio ordine
        BigDecimal totale = BigDecimal.ZERO;
        final List<OrdinePizza> ordiniPizzaEntity = new ArrayList<>();

        for (DettaglioOrdineDTO dettaglioOrdineDTO: nuovoOrdineDTO.getDettaglioOrdine()){
            OrdinePizza ordinePizza = new OrdinePizza();
            //set del codice ordine sul dettaglio

            ordinePizza.setOrdine(nuovoOrdineEntity);

            Pizza pizza = pizzaRepository.findByNome(dettaglioOrdineDTO.getPizza());
            if(pizza ==null){
                throw new EntityNotFoundException("Pizza " + dettaglioOrdineDTO.getPizza() + " non trovata");
            }
            //set del nome pizza sul dettaglio dell'ordine
            ordinePizza.setPizza(pizza);
            ordinePizza.setQuantita(dettaglioOrdineDTO.getQuantita());
            BigDecimal prezzobase = pizza.getPrezzo().multiply(BigDecimal.valueOf(dettaglioOrdineDTO.getQuantita()));

            //setto info extra sul dettaglio dell'ordine
            BigDecimal prezzoExtra = BigDecimal.ZERO;
            List<OrdinePizzaIngredienteExtra> ingredientiExtraEntity = new ArrayList<>();

            for(IngredienteExtraDTO extraDto: dettaglioOrdineDTO.getExtra()){
                IngredienteExtra ingredienteExtraEntity = ingredienteExtraRepository.findByNome(extraDto.getNome());
                if(ingredienteExtraEntity == null){
                    throw new EntityNotFoundException("Ingrediente extra " + extraDto.getNome() + " non trovato");
                }
                OrdinePizzaIngredienteExtra ordinePizzaIngredienteExtraEntity = new OrdinePizzaIngredienteExtra();
                ordinePizzaIngredienteExtraEntity.setOrdinePizza(ordinePizza);
                ordinePizzaIngredienteExtraEntity.setIngredienteExtra(ingredienteExtraEntity);
                //aggiungo tutti gli ingredienti nell'array extra previa verfica dell'esistenza sul db
                ingredientiExtraEntity.add(ordinePizzaIngredienteExtraEntity);
                prezzoExtra = prezzoExtra.add(ingredienteExtraEntity.getPrezzo().multiply(BigDecimal.valueOf(dettaglioOrdineDTO.getQuantita())));
            }


            //set degli ingredienti extra all'ordine
            ordinePizza.setIngredientiExtra(ingredientiExtraEntity);
            //set del dettaglio dell'ordine completo
            ordiniPizzaEntity.add(ordinePizza);

            /*DA NON FARE! PERCHè DA ECCEZZIONE  "could not execute statement [Non è possibile inserire
             il valore NULL nella colonna 'id_ordine' della tabella 'awesomepizza.dbo.ordini_pizze'.
            ordinePizzaRepository.saveAll(ordiniPizzaEntity);

            totale = totale.add(prezzobase).add(prezzoExtra);
        }

        nuovoOrdineEntity.setTotale(totale);
        nuovoOrdineEntity.setPizze(ordiniPizzaEntity);

        Pagamento pagamentoEntity = new Pagamento();
        setPagamentoEntity(pagamentoEntity, nuovoOrdineEntity, nuovoOrdineDTO.getMetodoPagamento());
        //faccio set dell'ordine sul pagamento perche la mia tabella contiene il campo ordine _id.
        pagamentoEntity.setOrdine(nuovoOrdineEntity);
        //Questo permette di avere l'informazione metodoPagamento nell'oggetto pagamento che utilizerò qui
        nuovoOrdineEntity.setPagamento(pagamentoEntity);
        
         //qui viene salvato a db anche il pagamento perchè ho cascade = CascadeType.ALL. Leggere alla riga 52 della classe Ordine
        ordiniRepository.save(nuovoOrdineEntity);



        return  nuovoOrdineEntity.getCodiceOrdine();
    }*/

    @Transactional
    public List<String> nuoviOrdini(List<OrdineDTO> dto) {
        List <String> codiciOrdini = new ArrayList<>();
        for (OrdineDTO ordineDTO: dto){
            Cliente cliente = clientiRepository.findById(ordineDTO.getClienteId())
                    .orElseThrow(() -> new EntityNotFoundException("Cliente non trovato"));

            Ordine ordine = new Ordine();
            ordine.setCodiceOrdine(generaCodice());
            ordine.setDataOrdine(LocalDateTime.now());
            ordine.setCliente(cliente);

            BigDecimal totale = BigDecimal.ZERO;

            for (DettaglioOrdineDTO det : ordineDTO.getDettaglioOrdine()) {
                Pizza pizza = pizzaRepository.findByNome(det.getPizza());
                if (pizza == null) {
                    throw new EntityNotFoundException("Pizza " + det.getPizza() + " non trovata");
                }

                OrdinePizza ordinePizza = new OrdinePizza();



                ordinePizza.setPizza(pizza);
                ordinePizza.setQuantita(det.getQuantita());

                BigDecimal prezzoBase = pizza.getPrezzo().multiply(BigDecimal.valueOf(det.getQuantita()));
                BigDecimal prezzoExtra = BigDecimal.ZERO;
                List<OrdinePizzaIngredienteExtra> extras = new ArrayList<>();
                for (IngredienteExtraDTO extraDto : det.getExtra()) {
                    IngredienteExtra ingrediente = ingredienteExtraRepository.findByNome(extraDto.getNome());
                    if (ingrediente == null) {
                        throw new EntityNotFoundException("Ingrediente extra " + extraDto.getNome() + " non trovato");
                    }

                    OrdinePizzaIngredienteExtra ordineIngredientaExtra = new OrdinePizzaIngredienteExtra();
                    ordineIngredientaExtra.setOrdinePizza(ordinePizza);
                    ordineIngredientaExtra.setIngredienteExtra(ingrediente);
                    extras.add(ordineIngredientaExtra);

                    prezzoExtra = prezzoExtra.add(ingrediente.getPrezzo().multiply(BigDecimal.valueOf(det.getQuantita())));
                }
                ordinePizza.setIngredientiExtra(extras);



                //FONDAMENTALE PER GARANTIRE LA BIDIREZIONALITà CON IL CASCADE.ALL
                ordinePizza.setOrdine(ordine);
                ordine.getPizze().add(ordinePizza); //Questa riga è fondamentale per evitare il secondo save a db di OrdinePizza e mantere solo quello sull'ordine a r.263
                // per evitare il null pointer quando invoco getPizze() devo inizializzare l'array pizzeOrdinate nel construttore dell'ordine

                totale = totale.add(prezzoBase).add(prezzoExtra);
            }

            ordine.setTotale(totale);

            Pagamento pagamento = new Pagamento();
            pagamento.setMetodo(ordineDTO.getMetodoPagamento());
            pagamento.setImporto(totale);
            pagamento.setData(LocalDateTime.now());
            pagamento.setStatoPagamento(Pagamento.StatoPagamento.DA_PAGARE);
            pagamento.setOrdine(ordine);
            ordine.setPagamento(pagamento);




        /*
        Con la configurazione corretta (cascade=ALL, lista inizializzata, relazioni impostate su entrambi i lati),
        ti basta solo ordiniRepository.save(ordine) e Hibernate persiste automaticamente anche le OrdinePizza
        */
            ordiniRepository.save(ordine);
            codiciOrdini.add(ordine.getCodiceOrdine());
        }


        return codiciOrdini;
    }

    @Transactional
    public String nuovoOrdine(OrdineDTO dto) {
        Cliente cliente = clientiRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente non trovato"));

        Ordine ordine = new Ordine();
        ordine.setCodiceOrdine(generaCodice());
        ordine.setDataOrdine(LocalDateTime.now());
        ordine.setCliente(cliente);

        BigDecimal totale = BigDecimal.ZERO;

        for (DettaglioOrdineDTO det : dto.getDettaglioOrdine()) {
            Pizza pizza = pizzaRepository.findByNome(det.getPizza());
            if (pizza == null) {
                throw new EntityNotFoundException("Pizza " + det.getPizza() + " non trovata");
            }

            OrdinePizza ordinePizza = new OrdinePizza();



            ordinePizza.setPizza(pizza);
            ordinePizza.setQuantita(det.getQuantita());

            BigDecimal prezzoBase = pizza.getPrezzo().multiply(BigDecimal.valueOf(det.getQuantita()));
            BigDecimal prezzoExtra = BigDecimal.ZERO;
            List<OrdinePizzaIngredienteExtra> extras = new ArrayList<>();
            for (IngredienteExtraDTO extraDto : det.getExtra()) {
                IngredienteExtra ingrediente = ingredienteExtraRepository.findByNome(extraDto.getNome());
                if (ingrediente == null) {
                    throw new EntityNotFoundException("Ingrediente extra " + extraDto.getNome() + " non trovato");
                }

                OrdinePizzaIngredienteExtra ordineIngredientaExtra = new OrdinePizzaIngredienteExtra();
                ordineIngredientaExtra.setOrdinePizza(ordinePizza);
                ordineIngredientaExtra.setIngredienteExtra(ingrediente);
                extras.add(ordineIngredientaExtra);

                prezzoExtra = prezzoExtra.add(ingrediente.getPrezzo().multiply(BigDecimal.valueOf(det.getQuantita())));
            }
            ordinePizza.setIngredientiExtra(extras);



            //FONDAMENTALE PER GARANTIRE LA BIDIREZIONALITà CON IL CASCADE.ALL
            ordinePizza.setOrdine(ordine);
            ordine.getPizze().add(ordinePizza); //Questa riga è fondamentale per evitare il secondo save a db di OrdinePizza e mantere solo quello sull'ordine a r.263
            // per evitare il null pointer quando invoco getPizze() devo inizializzare l'array pizzeOrdinate nel construttore dell'ordine

            totale = totale.add(prezzoBase).add(prezzoExtra);
        }

        ordine.setTotale(totale);

        Pagamento pagamento = new Pagamento();
        pagamento.setMetodo(dto.getMetodoPagamento());
        pagamento.setImporto(totale);
        pagamento.setData(LocalDateTime.now());
        pagamento.setStatoPagamento(Pagamento.StatoPagamento.DA_PAGARE);
        pagamento.setOrdine(ordine);
        ordine.setPagamento(pagamento);




        /*
        Con la configurazione corretta (cascade=ALL, lista inizializzata, relazioni impostate su entrambi i lati),
        ti basta solo ordiniRepository.save(ordine) e Hibernate persiste automaticamente anche le OrdinePizza
        */
        ordiniRepository.save(ordine);

        return ordine.getCodiceOrdine();
    }


    public BigDecimal calcolaTotaleordine(OrdineDTO ordineDTO, DettaglioOrdineDTO dettaglioOrdine, IngredienteExtraDTO extra){
        BigDecimal totale = BigDecimal.ZERO;
        //for(DettaglioOrdineDTO dettaglioOrdine : ordineDTO.getDettaglioOrdine()){
        BigDecimal prezzobase = dettaglioOrdine.getPrezzo().multiply(BigDecimal.valueOf(dettaglioOrdine.getQuantita()));

        BigDecimal prezzoExtra = BigDecimal.ZERO;
        //for(IngredienteExtraDTO extra: dettaglioOrdine.getExtra()){
        prezzoExtra = prezzoExtra.add(extra.getPrezzo().multiply(BigDecimal.valueOf(dettaglioOrdine.getQuantita())));
        //}
        totale = totale.add(prezzobase).add(prezzoExtra);
        //}
        return totale;
    }

    @Override
    @Transactional
    public OrdineDTO prendiInCaricoOrdine(String codiceOrdine) {
        List<Ordine> ordiniDaEvadere = ordiniRepository.findByCodiceOrdineAndStatoOrdineOrderByDataOrdineAsc(codiceOrdine,Ordine.StatoOrdine.DA_EVADERE);
        if(ordiniDaEvadere.isEmpty()){
            throw new EntityNotFoundException("Attenzione! Ordine " + codiceOrdine + " non presente o già preso in carico");
        }
        //prendi il primo della lista
        Ordine ordineInCarico =  ordiniDaEvadere.get(0);
        Pagamento pagamentoOrdine = ordineInCarico.getPagamento();
        if (pagamentoOrdine != null ){
            String metodoPagamento = pagamentoOrdine.getMetodo();
            if(!metodoPagamento.equals("contanti")  &&  pagamentoOrdine.getStatoPagamento() != Pagamento.StatoPagamento.PAGATO)
                throw new IllegalStateException("Il pagamento non è ancora stato effettuato");
        }
        ordineInCarico.setStatoOrdine(Ordine.StatoOrdine.IN_PREPARAZIONE);
        ordiniRepository.save(ordineInCarico);

        OrdineDTO dto = new OrdineDTO();
        dto.setStatoOrdine(ordineInCarico.getStatoOrdine());

        return dto;
    }

    @Override
    @Transactional
    public OrdineDTO completaOrdine(String codiceOrdine) {
        List<Ordine> ordiniInCorso = ordiniRepository.findByCodiceOrdineAndStatoOrdine(codiceOrdine,Ordine.StatoOrdine.IN_PREPARAZIONE);

        if(ordiniInCorso.isEmpty()){
            throw new EntityNotFoundException("Attenzione! non ci sono ordini in preparazione");
        }
        Ordine ordineInCorso = ordiniInCorso.get(0);
        ordineInCorso.setStatoOrdine(Ordine.StatoOrdine.EVASO);
        ordiniRepository.save(ordineInCorso);
        OrdineDTO dto = new OrdineDTO();
        dto.setStatoOrdine(ordineInCorso.getStatoOrdine());
        return  dto;
    }

    @Override
    public List<OrdineDTO> getOrdini() {
        List<Ordine> ordini = ordiniRepository.findAll();
        if (ordini.isEmpty()) {
            throw new EntityNotFoundException("nessun ordine");
        }
        return ordineMapper.entityToDTOList(ordini);
    }

    @Override
    public OrdineDTO getOrdiniByCodice(String codice) {
            Ordine ordineByCodice = ordiniRepository.findByCodiceOrdine(codice);
        if (ordineByCodice == null) {
            throw new EntityNotFoundException("Nessun ordine con il codice: " + codice);
        }
            return  ordineMapper.entityToDTO(ordineByCodice);
    }

   /* @Override
    public PagamentoDTO creaPagamento(String codiceOrdine, PagamentoDTO dto) {
        Ordine ordine = ordiniRepository.findByCodiceOrdine(codiceOrdine);
        if(ordine == null){
            throw new EntityNotFoundException("ordine non trovato");
        }
        Pagamento pagamento = new Pagamento();
        pagamento.setOrdine(ordine);
        pagamento.setImporto(ordine.getTotale());
        pagamento.setMetodo(dto.getMetodo());
        pagamento.setStatoPagamento(Pagamento.StatoPagamento.IN_ATTESA);
        pagamentoRepository.save(pagamento);
        return dto;
    }*/

    @Override
    public List<OrdineDTO> getOrdiniInCoda() {
        List<Ordine> ordiniInCoda = ordiniRepository.findByStatoOrdineOrderByDataOrdineAsc(Ordine.StatoOrdine.DA_EVADERE);

        if(ordiniInCoda.isEmpty()){
            throw new EntityNotFoundException("Non ci sono ordini da evadere");
        }

        return ordineMapper.entityToDTOList(ordiniInCoda);
    }

    /*@Override
    @Transactional
    public void archivioOrdini() {
        LocalDateTime unaSettimanaFa = LocalDateTime.now().minusDays(7);
        List<Ordine> ordiniDaArchiviare = ordiniRepository.findByDataOrdineBefore(unaSettimanaFa);

        if(ordiniDaArchiviare.isEmpty()){
            throw new EntityNotFoundException("nessun ordine da archiviare");
        }

        List<OrdineDTO> ordiniDaArchiviareDTO = ordineMapper.entityToDTOList(ordiniDaArchiviare);
        List<OrdineArchivio> ordiniArchivio = ordiniDaArchiviareDTO.stream()
                .map(ordineMapper::dtoToArchivio)
                .collect(Collectors.toList());
        archivioOrdiniRepository.saveAll(ordiniArchivio);
        ordiniRepository.deleteByDataOrdineBefore(unaSettimanaFa);
    }*/

    /*@Override
    public void setPagamentoEntity( Pagamento pagamentoEntity, Ordine ordineEntity, String metodoPagamento) {
        pagamentoEntity.setId(ordineEntity.getId());
        pagamentoEntity.setMetodo(metodoPagamento);
        pagamentoEntity.setImporto(ordineEntity.getTotale());
        pagamentoEntity.setData(LocalDateTime.now());
    }*/



    /*public BigDecimal calcolaTotaleordine2(Ordine ordine){
        BigDecimal totale = BigDecimal.ZERO;
        for(OrdinePizza ordinePizza : ordine.getPizze()){
            BigDecimal prezzobase = ordinePizza.getPizza().getPrezzo().multiply(BigDecimal.valueOf(ordinePizza.getQuantita()));

            BigDecimal prezzoExtra = BigDecimal.ZERO;
            for(OrdinePizzaIngredienteExtra ordinePizzaIngredienteExtra: ordinePizza.getIngredientiExtra()){
                prezzoExtra = prezzoExtra.add(ordinePizzaIngredienteExtra.getIngredienteExtra().getPrezzo().multiply(BigDecimal.valueOf(ordinePizza.getQuantita())));
            }
            totale = totale.add(prezzobase).add(prezzoExtra);
        }
        return totale;
    }*/
}
