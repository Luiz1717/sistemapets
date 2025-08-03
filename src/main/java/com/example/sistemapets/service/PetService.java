package com.example.sistemapets.service;

import com.example.sistemapets.model.Dono;
import com.example.sistemapets.model.Pet;
import com.example.sistemapets.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private DonoService donoService;

    public List<Pet> listar() {
        return petRepository.findAll();
    }

    public Pet cadastrar(Pet pet, String cpfDono) {
        Dono dono = donoService.buscarPorCpf(cpfDono);
        pet.setDono(dono);
        return petRepository.save(pet);
    }
}
