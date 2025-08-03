package com.example.sistemapets.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Dono {
    @Id
    private String cpf;
    private String nome;
    private String telefone;
    public void setCpf(String cpf2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setCpf'");
    }
    public void setNome(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setNome'");
    }
    public void setTelefone(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setTelefone'");
    }

    // Getters e setters
}
