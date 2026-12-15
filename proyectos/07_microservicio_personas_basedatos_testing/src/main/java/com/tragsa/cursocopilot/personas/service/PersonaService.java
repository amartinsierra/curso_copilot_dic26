package com.tragsa.cursocopilot.personas.service;

import java.util.List;

import com.tragsa.cursocopilot.personas.domain.Persona;

public interface PersonaService {
	Persona crearPersona(Persona persona);
	Persona obtenerPersonaPorDni(String dni);
	Persona eliminarPersona(String dni);
	List<Persona> obtenerTodasLasPersonas();
}
