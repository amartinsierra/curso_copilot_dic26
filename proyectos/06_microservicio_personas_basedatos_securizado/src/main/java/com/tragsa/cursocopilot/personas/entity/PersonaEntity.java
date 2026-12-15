package com.tragsa.cursocopilot.personas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "personas")
public class PersonaEntity {
	//definición de atributos de la entidad PersonaEntity, que serán los mismos
	//que los de la clase Persona del domain. La primary key es el dni
	@Id
	private String dni;
	private String nombre;
	private int edad;
	private String email;
	//constructores, getters y setters
	public PersonaEntity() {
		super();
	}
	public PersonaEntity(String dni, String nombre, int edad, String email) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.edad = edad;
		this.email = email;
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
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
