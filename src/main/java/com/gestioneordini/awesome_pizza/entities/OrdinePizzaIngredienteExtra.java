package com.gestioneordini.awesome_pizza.entities;

import jakarta.persistence.*;
import org.springframework.lang.NonNull;

import java.util.List;

@Entity
@Table(name = "ordine_pizze_ingredienti_extra")
public class OrdinePizzaIngredienteExtra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_ordine_pizza")
    @NonNull
    private OrdinePizza ordinePizza;

    @ManyToOne
    @JoinColumn(name = "id_ingrediente_extra")
    @NonNull
    private IngredienteExtra ingredienteExtra;

    public OrdinePizzaIngredienteExtra() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @NonNull
    public OrdinePizza getOrdinePizza() {
        return ordinePizza;
    }

    public void setOrdinePizza(@NonNull OrdinePizza ordinePizza) {
        this.ordinePizza = ordinePizza;
    }

    @NonNull
    public IngredienteExtra getIngredienteExtra() {
        return ingredienteExtra;
    }

    public void setIngredienteExtra(@NonNull IngredienteExtra ingredienteExtra) {
        this.ingredienteExtra = ingredienteExtra;
    }
}
