package com.gestioneordini.awesome_pizza.entities;

import jakarta.persistence.*;
import org.springframework.lang.NonNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ordini")
public class Ordine {

    public enum StatoOrdine {
        DA_EVADERE,
        EVASO,
        IN_PREPARAZIONE
    }




    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codice_ordine")
    private  String codiceOrdine;

    @Column(name = "stato")
    @NonNull
    @Enumerated(EnumType.STRING)
    private StatoOrdine statoOrdine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    @NonNull
    private Cliente cliente;

    @Column(name = "data_ordine")
    @NonNull
    private LocalDateTime dataOrdine;

    private BigDecimal totale;

    //tutte le operazioni fatte su Ordine vengono propagate anche al Ordine pizza collegato.
    @OneToMany(mappedBy = "ordine", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<OrdinePizza> pizzeOrdinate;

    //cascade = CascadeType.ALL significa che tutte le operazioni fatte su Ordine (propietario) vengono propagate anche al Pagamento collegato.
    /*Mappatura consigliata (Ordine → Pagamento)
    ha più senso che l’Ordine sia proprietario del rapporto (un ordine ha un pagamento).*/
    @OneToOne(  mappedBy = "ordine",
               cascade = CascadeType.ALL,
                orphanRemoval = true
    )
    private Pagamento pagamento;

    public Ordine() {
        this.pizzeOrdinate = new ArrayList<>();
        this.statoOrdine = StatoOrdine.DA_EVADERE;
    }



    public Integer getId() {
        return id;
    }

    public void setId(Integer idOrdine) {
        this.id = idOrdine;
    }


    public StatoOrdine getStatoOrdine() {
        return statoOrdine;
    }

    public void setStatoOrdine(StatoOrdine statoOrdine) {
        this.statoOrdine = statoOrdine;
    }


    public LocalDateTime getDataOrdine() {
        return dataOrdine;
    }

    public void setDataOrdine(LocalDateTime dataOrdine) {
        this.dataOrdine = dataOrdine;
    }

    @NonNull
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(@NonNull Cliente cliente) {
        this.cliente = cliente;
    }

    public BigDecimal getTotale() {
        return totale;
    }

    public void setTotale(BigDecimal totale) {
        this.totale = totale;
    }

    public List<OrdinePizza> getPizze() {
        return pizzeOrdinate;
    }

    public void setPizze(List<OrdinePizza> pizze) {
        this.pizzeOrdinate = pizze;
    }

    public String getCodiceOrdine() {
        return codiceOrdine;
    }

    public void setCodiceOrdine(String codiceOrdine) {
        this.codiceOrdine = codiceOrdine;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }
}

