package com.FestitivaEventos.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FestitivaEventos.model.Usuario;


@Repository

public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {
	
	/*
	 * Optional<Usuario> findByEmail(String email); Optional<Usuario>
	 * findByUsername(String username);
	 */

}
