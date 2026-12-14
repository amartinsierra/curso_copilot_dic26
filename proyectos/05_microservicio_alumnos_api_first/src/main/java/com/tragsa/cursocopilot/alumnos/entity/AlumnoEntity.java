package com.tragsa.cursocopilot.alumnos.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "alumnos")	
public class AlumnoEntity {
	//declara los mismos atributos que la clase Alumno del paquete domain, pero con anotaciones de JPA para mapearlos a la tabla "alumnos" de la base de datos
	@Id
	private String dni;
	private String nombre;
	private String email;
	private String curso;
	private Float calificacion;
	//constructor vacío
	public AlumnoEntity() {
		super();
	}
	//constructor con todos los atributos
	public AlumnoEntity(String dni, String nombre, String email, String curso, Float calificacion) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.email = email;
		this.curso = curso;
		this.calificacion = calificacion;
	}
	//getters y setters
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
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
	public String getCurso() {
		return curso;
	}
	public void setCurso(String curso) {
		this.curso = curso;
	}
	public Float getCalificacion() {
		return calificacion;
	}
	public void setCalificacion(Float calificacion) {
		this.calificacion = calificacion;
	}
	
}
