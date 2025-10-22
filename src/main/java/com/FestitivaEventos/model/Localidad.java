package com.FestitivaEventos.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "localidad")
public class Localidad {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idLocalidad;
	private String nombre;
	
	

	@OneToMany(mappedBy = "localidad")
	private List<Boleta> boleta;



	public Localidad() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Localidad(Integer idLocalidad, String nombre, List<Boleta> boleta) {
		super();
		this.idLocalidad = idLocalidad;
		this.nombre = nombre;
		this.boleta = boleta;
	}



	public Integer getIdLocalidad() {
		return idLocalidad;
	}



	public void setIdLocalidad(Integer idLocalidad) {
		this.idLocalidad = idLocalidad;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public List<Boleta> getBoleta() {
		return boleta;
	}



	public void setBoleta(List<Boleta> boleta) {
		this.boleta = boleta;
	}



	@Override
	public String toString() {
		return "Localidad [idLocalidad=" + idLocalidad + ", nombre=" + nombre + ", boleta=" + boleta + "]";
	}
	

	
}
