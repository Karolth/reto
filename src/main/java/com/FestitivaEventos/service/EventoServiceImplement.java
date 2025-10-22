package com.FestitivaEventos.service;

import com.FestitivaEventos.model.Evento;
import com.FestitivaEventos.repository.IEventoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class EventoServiceImplement implements IEventoService {

    @Autowired
    private IEventoRepository eventoRepository;

    @Override
    public Evento guardarEvento(Evento evento) {
        return eventoRepository.save(evento);
    }

    @Override
    public List<Evento> listarEventos() {
        return eventoRepository.findAll();
    }

	@Override
	public void eliminarEvento(Long id) {
		// TODO Auto-generated method stub
		
	}

//    @Override
//    public Evento obtenerEventoPorId(Long id) {
//        return eventoRepository.findById(id).orElse(null);
//    }
//
//    @Override
//    public void eliminarEvento(Long id) {
//        eventoRepository.deleteById(id);
//    }

//    @Override
//    public List<Evento> buscarPorFecha(LocalDate fecha) {
//        LocalDateTime inicio = fecha.atStartOfDay();
//        LocalDateTime fin = fecha.atTime(LocalTime.MAX);
//        return eventoRepository.findByInicioBetween(inicio, fin);
//    }
}
