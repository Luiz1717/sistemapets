package com.example.sistemapets.model;

import jakarta.persistence.*;

@Entity
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String raca;

    @ManyToOne
    private Dono dono;

    public void setDono(Dono dono2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDono'");
    }

    // Getters e setters
}
