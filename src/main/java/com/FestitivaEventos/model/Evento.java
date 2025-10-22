package com.FestitivaEventos.model;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "eventos")
public class Evento {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idEventos;
	private String nombre;
	private String descripcion;
	private Date fin;
	private Date inicio;
	

	@OneToMany(mappedBy = "evento")
	private List<Compras> compras;
	

	@OneToMany(mappedBy = "evento")
	private List<EventoArtista> eventoArtista;
	

	/*
	 * @ManyToOne private Usuario usuario;
	 */
	
	public Evento() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Evento(Integer idEventos, String nombre, String descripcion, Date fin, Date inicio) {
		super();
		this.idEventos = idEventos;
		this.nombre = nombre;
		this.descripcion = descripcion;
//		this.fin = fin;
//		inicio = inicio;
	}

	public Integer getIdEventos() {
		return idEventos;
	}

	public void setIdEventos(Integer idEventos) {
		this.idEventos = idEventos;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getfin() {
		return fin;
	}

	public void setfin(Date fin) {
		this.fin = fin;
	}

	public Date getinicio() {
		return inicio;
	}

	public void setinicio(Date inicio) {
		inicio = this.inicio;
	}

	public List<Compras> getCompras() {
		return compras;
	}

	public void setCompras(List<Compras> compras) {
		this.compras = compras;
	}

	public List<EventoArtista> getEventoArtista() {
		return eventoArtista;
	}

	public void setEventoArtista(List<EventoArtista> eventoArtista) {
		this.eventoArtista = eventoArtista;
	}

	@Override
	public String toString() {
		return "Evento [idEventos=" + idEventos + ", nombre=" + nombre + ", descripcion=" + descripcion + ", fin="
				+ fin + ", inicio=" + inicio + ", compras=" + compras + ", eventoArtista=" + eventoArtista
				+ "]";
	}

	

	
	/*
	 * private Double precio; private Integer catidades;
	 */
	
	
	

}
