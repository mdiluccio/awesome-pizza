package com.gestioneordini.awesome_pizza.controller;

import com.gestioneordini.awesome_pizza.service.OrdineServiceImpl;
import com.gestioneordini.awesome_pizza.service.dto.OrdineDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/awesome-pizza")
public class OrdiniController {

    private final OrdineServiceImpl ordineService;

    @Autowired
    public OrdiniController(OrdineServiceImpl ordineService){
        this.ordineService = ordineService;
    }

    @GetMapping("/ordini")
    public List<OrdineDTO> getOrdini(){
        return ordineService.getOrdini();
    }

    @GetMapping("/ordini/{codiceOrdine}")
    public ResponseEntity<?> getOrdiniByCodice(@PathVariable("codiceOrdine") String codice){
        try {
             OrdineDTO ordine = ordineService.getOrdiniByCodice(codice);
             return ResponseEntity.ok(ordine);
        }catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }

    }

    @GetMapping("/ordiniInCoda")
    public ResponseEntity<List<?>> getOrdiniInCoda(){
        try {
            List<OrdineDTO> ordiniInCoda = ordineService.getOrdiniInCoda();
            return ResponseEntity.ok(ordiniInCoda);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }

    }

    @PostMapping("/nuoviOrdini")
    public ResponseEntity<?> nuoviOrdini(@RequestBody List<OrdineDTO> ordini){
        try{
            List<String> nuoviOrdini = ordineService.nuoviOrdini(ordini);
            StringBuilder messaggio = new StringBuilder("Nuovi ordini emessi: " + "\n");
            for(String nuovoOrdine: nuoviOrdini){
                messaggio.append(nuovoOrdine).append("\n");
            }
            return new ResponseEntity<>(messaggio, HttpStatus.OK);


        } catch (IllegalStateException illegalStateException) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(illegalStateException.getMessage());
        } catch (EntityNotFoundException entityNotFoundException) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(entityNotFoundException.getMessage());
        }
    }

    @PostMapping("/nuovoOrdine")
    public ResponseEntity<?> nuovoOrdine(@RequestBody OrdineDTO ordine){
        try{
            String codiceOrdine = ordineService.nuovoOrdine(ordine);
            StringBuilder messaggio = new StringBuilder("Nuovo ordine emesso: " );
            messaggio.append(codiceOrdine);

            return new ResponseEntity<>(messaggio, HttpStatus.OK);

        } catch (IllegalStateException illegalStateException) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(illegalStateException.getMessage());
        } catch (EntityNotFoundException entityNotFoundException) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(entityNotFoundException.getMessage());
        }
    }

    @PutMapping("/gestisciOrdine/prendiInCarico/{codiceOrdine}")
    public ResponseEntity<Map<String, String>> prendiInCarico(@PathVariable("codiceOrdine") String codiceOrdine){
        try {
            ordineService.prendiInCaricoOrdine(codiceOrdine);
            return ResponseEntity.ok(Map.of("message", "Ordine " + codiceOrdine + " preso in carico"));
        }catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/gestisciOrdine/completaOrdine/{codiceOrdine}")
    public ResponseEntity<Map<String, String>> completaOrdine(@PathVariable("codiceOrdine") String codiceOrdine){
        try {
            ordineService.completaOrdine(codiceOrdine);
            return ResponseEntity.ok(Map.of("message","Ordine " + codiceOrdine + " completato"));
        }catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    /*@PostMapping("{codice}/nuovoPagamento")
    public ResponseEntity<?> creaPagamento(@PathVariable("codice") String codiceOrdine, @RequestBody PagamentoDTO pagamentoDto){
        try {
           ordineService.creaPagamento(codiceOrdine,pagamentoDto);
           return new ResponseEntity<>("Nuovo ordine " + codiceOrdine + "aggiunto al carrello", HttpStatus.OK);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }*/



}
