package com.tragsa.cursocopilot.personas.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tragsa.cursocopilot.personas.domain.Persona;
@Service
public class PersonaServiceImpl implements PersonaService {
	List<Persona> personas;
	//crea un constructor en el que se inicialice la lista de personas
	//con un arraylist de cinco personas con datos ficticios
	public PersonaServiceImpl() {
		personas = new ArrayList<>(
				List.of(
			new Persona("Juan", "12345678A", "juan@example.com", 25),
			new Persona("Ana", "23456789B", "ana@example.com", 30),
			new Persona("Luis", "34567890C", "luis@example.com", 28),
			new Persona("Marta", "45678901D", "marta@example.com", 35),
			new Persona("Carlos", "56789012E", "carlos@example.com", 40)
		));
	}

	@Override
	public Persona crearPersona(Persona persona) {
		//añade la persona a lista en caso de que el dni no exista en la lista y devuelva la persona creada, en caso contrario devuelve null
		//utiliza programación funcional para comprobar si el dni existe en la lista
		if (personas.stream().anyMatch(p -> p.getDni().equals(persona.getDni()))) {
			return null;
		} else {
			personas.add(persona);
			return persona;
		}
	}

	@Override
	public Persona obtenerPersonaPorDni(String dni) {
		//utiliza programación funcional para buscar la persona por dni
		return personas.stream().filter(p -> p.getDni().equals(dni)).findFirst().orElse(null);
	}

	@Override
	public Persona eliminarPersona(String dni) {
		//Elimina la persona de la lista en caso de que el dni exista en la lista y devuelva la persona eliminada, en caso contrario devuelve null
		Persona persona = obtenerPersonaPorDni(dni);
		if (persona != null) {
			personas.remove(persona);
			return persona;
		} else {
			return null;
		}
	}

	@Override
	public List<Persona> obtenerTodasLasPersonas() {
		//Devuelve la lista de todas las personas
		return personas;
	}

}
