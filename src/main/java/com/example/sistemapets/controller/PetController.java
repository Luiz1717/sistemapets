package com.example.sistemapets.controller;

import com.example.sistemapets.model.Pet;
import com.example.sistemapets.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {

    @Autowired
    private PetService petService;

    @GetMapping
    public List<Pet> listarPets() {
        return petService.listar();
    }

    @PostMapping
    public ResponseEntity<Pet> novoPet(@RequestBody Pet pet, @RequestParam String cpfDono) {
        Pet novo = petService.cadastrar(pet, cpfDono);
        return ResponseEntity.ok(novo);
    }
}
