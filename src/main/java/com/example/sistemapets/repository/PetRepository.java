package com.example.sistemapets.repository;

import com.example.sistemapets.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {}
