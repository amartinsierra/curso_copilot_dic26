// Entidad creada según skill
package com.tragsa.cursocopilot.microcarpetas.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "historicos")
public class Historico {

	@Id
	private Long idHistorico;
	private String nombre;
	private String descripcion;
	private LocalDate fecha;

	public Historico() {
	}

	public Historico(Long idHistorico, String nombre, String descripcion, LocalDate fecha) {
		this.idHistorico = idHistorico;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.fecha = fecha;
	}

	public Historico(String nombre, String descripcion, LocalDate fecha) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.fecha = fecha;
	}

	public Long getIdHistorico() {
		return idHistorico;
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

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
}
