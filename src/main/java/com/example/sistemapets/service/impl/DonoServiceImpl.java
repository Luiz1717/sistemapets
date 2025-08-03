package com.example.sistemapets.service.impl;

import com.example.sistemapets.model.Dono;
import com.example.sistemapets.repository.DonoRepository;
import com.example.sistemapets.service.DonoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DonoServiceImpl implements DonoService {

    @Autowired
    private DonoRepository donoRepository;

    public Dono buscarPorCpf(String cpf) {
        return donoRepository.findById(cpf)
            .orElseGet(() -> {
                Dono novo = new Dono();
                novo.setCpf(cpf);
                novo.setNome("Dono Fictício");
                novo.setTelefone("0000-0000");
                return donoRepository.save(novo);
            });
    }
}
