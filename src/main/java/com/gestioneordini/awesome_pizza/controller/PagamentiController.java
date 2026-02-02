package com.gestioneordini.awesome_pizza.controller;


import com.gestioneordini.awesome_pizza.service.PagamentiServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/awesome-pizza")
public class PagamentiController {

    private final PagamentiServiceImpl pagamentiService;

    @Autowired
    public PagamentiController( PagamentiServiceImpl pagamentiService){
        this.pagamentiService = pagamentiService;
    }

    @GetMapping("/{id}/eseguiPagamento")
    public String esegui(@PathVariable("id") Integer id){
        return pagamentiService.pagamentoOrdine(id);
    }
}
