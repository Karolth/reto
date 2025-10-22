package com.FestitivaEventos.service;

import com.FestitivaEventos.model.Evento;

import java.time.LocalDate;
import java.util.List;

public interface IEventoService {
    Evento guardarEvento(Evento evento);
    List<Evento> listarEventos();
//    Evento obtenerEventoPorId(Long id);
    void eliminarEvento(Long id);
//    List<Evento> buscarPorFecha(LocalDate fecha);
}
