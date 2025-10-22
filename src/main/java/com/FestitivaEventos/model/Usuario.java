package com.FestitivaEventos.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity //Anotaciones JPA
@Table(name = "usuarios")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //ANOTACION AUTOINCREMENTABLE
	private Integer idUsuario;
	private String nombre;
	private String email;
	private String password;
	private String tipo;
	

	@OneToMany(mappedBy = "usuario")
	private List<Compras> compras;


	public Usuario() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Usuario(Integer idUsuario, String nombre, String email, String password, String tipo) {
		super();
		this.idUsuario = idUsuario;
		this.nombre = nombre;
		this.email = email;
		this.password = password;
		this.tipo = tipo;
	}


	public Integer getIdUsuario() {
		return idUsuario;
	}


	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getTipo() {
		return tipo;
	}


	public void setTipo(String tipo) {
		this.tipo = tipo;
	}


	public List<Compras> getCompras() {
		return compras;
	}


	public void setCompras(List<Compras> compras) {
		this.compras = compras;
	}


	@Override
	public String toString() {
		return "Usuario [idUsuario=" + idUsuario + ", nombre=" + nombre + ", email=" + email + ", password=" + password
				+ ", tipo=" + tipo + ", compras=" + compras + "]";
	}
	
	
	
}
