package com.FestitivaEventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FestitivaEventos.model.Boleta;
import com.FestitivaEventos.repository.BoletaRepository;

@RestController
@RequestMapping("/boletas")
public class BoletaController {
    @Autowired
    private BoletaRepository boletaRepository;

    @PostMapping
    public Boleta crearBoleta(@RequestBody Boleta boleta) {
        return boletaRepository.save(boleta);
    }
}
