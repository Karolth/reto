package com.FestitivaEventos.service;

import java.util.List;
import java.util.Optional;

import com.FestitivaEventos.model.Usuario;



public interface IUsuarioService {
//metodo CRUD

	public Usuario save(Usuario usuario);

	public Optional<Usuario> get(Integer id);

	public void update(Usuario usuario);

	public void delete(Integer id);
	
	// el imail es por la busqueda para el login o el usurio de inicio de secion

	Optional<Usuario> findByEmail(String email);

	Optional<Usuario> findById(Integer id);

	List<Usuario> findAll();

}
