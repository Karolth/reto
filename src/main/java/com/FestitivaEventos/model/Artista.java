package com.FestitivaEventos.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "artista")
public class Artista {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idLocalidad;
	private String nombres;
	private String apellidps;
	private String generoMusical;
	private String ciudadOrigen;
	
	

	@OneToMany(mappedBy = "artista")
	private List<EventoArtista> eventoArtista;



	public Artista() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Integer getIdLocalidad() {
		return idLocalidad;
	}



	public void setIdLocalidad(Integer idLocalidad) {
		this.idLocalidad = idLocalidad;
	}



	public String getNombres() {
		return nombres;
	}



	public void setNombres(String nombres) {
		this.nombres = nombres;
	}



	public String getApellidps() {
		return apellidps;
	}



	public void setApellidps(String apellidps) {
		this.apellidps = apellidps;
	}



	public String getGeneroMusical() {
		return generoMusical;
	}



	public void setGeneroMusical(String generoMusical) {
		this.generoMusical = generoMusical;
	}



	public String getCiudadOrigen() {
		return ciudadOrigen;
	}



	public void setCiudadOrigen(String ciudadOrigen) {
		this.ciudadOrigen = ciudadOrigen;
	}



	public List<EventoArtista> getEventoArtista() {
		return eventoArtista;
	}



	public void setEventoArtista(List<EventoArtista> eventoArtista) {
		this.eventoArtista = eventoArtista;
	}



	public Artista(Integer idLocalidad, String nombres, String apellidps, String generoMusical, String ciudadOrigen,
			List<EventoArtista> eventoArtista) {
		super();
		this.idLocalidad = idLocalidad;
		this.nombres = nombres;
		this.apellidps = apellidps;
		this.generoMusical = generoMusical;
		this.ciudadOrigen = ciudadOrigen;
		this.eventoArtista = eventoArtista;
	}



	@Override
	public String toString() {
		return "Artista [idLocalidad=" + idLocalidad + ", nombres=" + nombres + ", apellidps=" + apellidps
				+ ", generoMusical=" + generoMusical + ", ciudadOrigen=" + ciudadOrigen + ", eventoArtista="
				+ eventoArtista + "]";
	}
	
	
}
