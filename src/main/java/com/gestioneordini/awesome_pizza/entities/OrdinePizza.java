package com.gestioneordini.awesome_pizza.entities;

import jakarta.persistence.*;
import org.springframework.lang.NonNull;

import java.util.List;

@Entity
@Table(name = "ordini_pizze")
public class OrdinePizza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_ordine")
    @NonNull
    private Ordine ordine;

    @ManyToOne
    @JoinColumn(name = "id_pizza")
    @NonNull
    private Pizza pizza;

    private int quantita;

    @OneToMany(mappedBy = "ordinePizza", cascade = CascadeType.ALL)
    private List<OrdinePizzaIngredienteExtra> ingredientiExtra;


    public OrdinePizza(@NonNull Ordine ordine, @NonNull Pizza pizza, int quantita) {
        this.ordine = ordine;
        this.pizza = pizza;
        this.quantita = quantita;
    }

    public OrdinePizza() {}

    public OrdinePizza(String ordine, Pizza pizza, int quantita) {
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @NonNull
    public Ordine getOrdine() {
        return ordine;
    }

    public void setOrdine(@NonNull Ordine ordine) {
        this.ordine = ordine;
    }

    @NonNull
    public Pizza getPizza() {
        return pizza;
    }

    public void setPizza(@NonNull Pizza pizza) {
        this.pizza = pizza;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public List<OrdinePizzaIngredienteExtra> getIngredientiExtra() {
        return ingredientiExtra;
    }

    public void setIngredientiExtra(List<OrdinePizzaIngredienteExtra> ingredientiExtra) {
        this.ingredientiExtra = ingredientiExtra;
    }
}
