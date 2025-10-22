package com.FestitivaEventos.model;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "compras")
public class Compras {

	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idCompra;
	private Integer catidad;
	private Double valorTotal;
	private Boolean Estado;
	private Date fecha;


	
	  @ManyToOne 
	  private Usuario usuario;
	

	  @ManyToOne 
	  private Evento evento;
	  
	  @ManyToOne 
	  private Localidad localidad;

	  public Compras() {
		super();
		// TODO Auto-generated constructor stub
	  }

	  public Compras(Integer idCompra, Integer catidad, Double valorTotal, Boolean estado, Date fecha,
			List<Evento> eventos, List<EventoArtista> eventoArtista, List<Boleta> boleta, Usuario usuario,
			Evento evento, Localidad localidad) {
		super();
		this.idCompra = idCompra;
		this.catidad = catidad;
		this.valorTotal = valorTotal;
		Estado = estado;
		this.fecha = fecha;
	
		this.usuario = usuario;
		this.evento = evento;
		this.localidad = localidad;
	  }

	  public Integer getIdCompra() {
		  return idCompra;
	  }

	  public void setIdCompra(Integer idCompra) {
		  this.idCompra = idCompra;
	  }

	  public Integer getCatidad() {
		  return catidad;
	  }

	  public void setCatidad(Integer catidad) {
		  this.catidad = catidad;
	  }

	  public Double getValorTotal() {
		  return valorTotal;
	  }

	  public void setValorTotal(Double valorTotal) {
		  this.valorTotal = valorTotal;
	  }

	  public Boolean getEstado() {
		  return Estado;
	  }

	  public void setEstado(Boolean estado) {
		  Estado = estado;
	  }

	  public Date getFecha() {
		  return fecha;
	  }

	  public void setFecha(Date fecha) {
		  this.fecha = fecha;
	  }

	 

	  public Usuario getUsuario() {
		  return usuario;
	  }

	  public void setUsuario(Usuario usuario) {
		  this.usuario = usuario;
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

	  @Override
	  public String toString() {
		return "Compras [idCompra=" + idCompra + ", catidad=" + catidad + ", valorTotal=" + valorTotal + ", Estado="
				+ Estado + ", fecha=" + fecha + ", usuario=" + usuario + ", evento=" + evento + ", localidad="
				+ localidad + "]";
	  }

	
	  
}
