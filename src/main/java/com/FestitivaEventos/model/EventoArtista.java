package com.FestitivaEventos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "eventosArtista")
public class EventoArtista {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idEventoArtista;
	
	@ManyToOne
	private Evento evento;
	@ManyToOne
	private Artista artista;
}
