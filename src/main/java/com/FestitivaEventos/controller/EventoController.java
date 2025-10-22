package com.FestitivaEventos.controller;

import com.FestitivaEventos.model.Evento;
import com.FestitivaEventos.service.IEventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private IEventoService eventoService;

    @PostMapping
    public ResponseEntity<Evento> crearEvento(@RequestBody Evento evento) {
        Evento nuevo = eventoService.guardarEvento(evento);
        return ResponseEntity.ok(nuevo);
    }

    @GetMapping
    public List<Evento> listarEventos() {
        return eventoService.listarEventos();
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<Evento> obtenerEventoPorId(@PathVariable Long id) {
//        Evento evento = eventoService.obtenerEventoPorId(id);
//        return evento != null ? ResponseEntity.ok(evento) : ResponseEntity.notFound().build();
//    }

//    @GetMapping("/fecha/{fecha}")
//    public List<Evento> buscarPorFecha(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
//        return eventoService.buscarPorFecha(fecha);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEvento(@PathVariable Long id) {
        eventoService.eliminarEvento(id);
        return ResponseEntity.noContent().build();
    }
}
