package com.tragsa.cursocopilot.personas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tragsa.cursocopilot.personas.domain.Persona;
import com.tragsa.cursocopilot.personas.mapper.PersonaMapper;
import com.tragsa.cursocopilot.personas.repository.PersonaRepository;
@Service
public class PersonaServiceImpl implements PersonaService {
	//declara una variable PersonaRepository y otra PersonaMapper
	//e inyectalas mediante el constructor. No utilices nombres cualificados
	//para referirte a clases e interfaces de otros paquetes, utiliza importaciones
	private final PersonaRepository personaRepository;
	private final PersonaMapper personaMapper;

	public PersonaServiceImpl(PersonaRepository personaRepository, PersonaMapper personaMapper) {
		this.personaRepository = personaRepository;
		this.personaMapper = personaMapper;
	}

	@Override
	public Persona crearPersona(Persona persona) {
		//añade la persona a lista en caso de que el dni no exista en la lista y devuelva la persona creada, en caso contrario devuelve null
		//utiliza el mapper para convertir el objeto Persona a PersonaEntity antes de guardarlo en la base de datos
		if (personaRepository.existsById(persona.getDni())) {
			return null;
		} else {
			com.tragsa.cursocopilot.personas.entity.PersonaEntity personaEntity = personaMapper.domainToEntity(persona);
			personaRepository.save(personaEntity);
			return persona;
		}
		
	}

	@Override
	public Persona obtenerPersonaPorDni(String dni) {
		//utiliza programación funcional para buscar la persona por dni
		return personaRepository.findById(dni).map(personaMapper::entityToDomain).orElse(null);
	}

	@Override
	public Persona eliminarPersona(String dni) {
		//Elimina la persona de la lista en caso de que el dni exista en la lista y devuelva la persona eliminada, en caso contrario devuelve null
		Persona persona = obtenerPersonaPorDni(dni);
		if (persona != null) {
			personaRepository.deleteById(dni);
			return persona;
		} else {
			return null;
		}
	}

	@Override
	public List<Persona> obtenerTodasLasPersonas() {
		//Devuelve la lista de todas las personas
		return personaRepository.findAll().stream().map(personaMapper::entityToDomain).toList();
	}

}
