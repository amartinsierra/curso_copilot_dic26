package com.tragsa.cursocopilot.personas.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tragsa.cursocopilot.personas.domain.Persona;
import com.tragsa.cursocopilot.personas.service.PersonaService;

@RestController
public class PersonaController {
	//Declara una variable PersonaService e inyectala mediante el constructor
	private final PersonaService personaService;
	public PersonaController(PersonaService personaService) {
		this.personaService = personaService;
	}
	//Implementa los métodos del controlador para cada una de las operaciones del servicio
	//devuelve siempre un ResponseEntity con el resultado de la operación y el código de estado correspondiente
	
	@GetMapping("/personas/{dni}")
	public ResponseEntity<Persona> obtenerPersonaPorDni(@PathVariable String dni) {
		Persona persona = personaService.obtenerPersonaPorDni(dni);
		if (persona != null) {
			return ResponseEntity.ok(persona);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	@GetMapping("/personas")
	public ResponseEntity<?> obtenerTodasLasPersonas() {
		return ResponseEntity.ok(personaService.obtenerTodasLasPersonas());
	}
	@PostMapping("/personas")
	public ResponseEntity<Persona> crearPersona(@RequestBody Persona persona) {
		Persona personaCreada = personaService.crearPersona(persona);
		if (personaCreada != null) {
			return ResponseEntity.ok(personaCreada);
		} else {
			return ResponseEntity.badRequest().build();
		}
	}
	@DeleteMapping("/personas/{dni}")
	public ResponseEntity<Persona> eliminarPersona(@PathVariable String dni) {
		Persona personaEliminada = personaService.eliminarPersona(dni);
		if (personaEliminada != null) {
			return ResponseEntity.ok(personaEliminada);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
}
