package com.FestitivaEventos.repository;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FestitivaEventos.model.Evento;


@Repository
public interface IEventoRepository extends JpaRepository<Evento, Integer>{

	Optional<Evento> findById(Integer idEvento);
//
//	void deleteById(Integer idEvento);
//
//	List<Evento> findByInicioBetween(LocalDateTime inicio, LocalDateTime fin);

	
	
}
