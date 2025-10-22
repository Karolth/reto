package com.FestitivaEventos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "boleta")
public class Boleta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idBoleta;
	private Double valor;
	private Integer cantidad;

	@ManyToOne
	private Evento evento;

	@ManyToOne
	private Localidad localidad;

	public Boleta() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getIdBoleta() {
		return idBoleta;
	}

	public void setIdBoleta(Integer idBoleta) {
		this.idBoleta = idBoleta;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	public Evento getEvento() {
		return evento;
	}

	public void setEvento(Evento evento) {
		this.evento = evento;
	}

	public Localidad getLocalidad() {
		return localidad;
	}

	public void setLocalidad(Localidad localidad) {
		this.localidad = localidad;
	}

	public Boleta(Integer idBoleta, Double valor, Integer cantidad, Evento evento, Localidad localidad) {
		super();
		this.idBoleta = idBoleta;
		this.valor = valor;
		this.cantidad = cantidad;
		this.evento = evento;
		this.localidad = localidad;
	}

	@Override
	public String toString() {
		return "Boleta [idBoleta=" + idBoleta + ", valor=" + valor + ", cantidad=" + cantidad + ", evento=" + evento
				+ ", localidad=" + localidad + "]";
	}

}
