package com.tragsa.cursocopilot.personas.mapper;

import org.springframework.stereotype.Component;

@Component
public class PersonaMapper {
	//método que convierte un objeto PersonaEntity a un objeto Persona
	public com.tragsa.cursocopilot.personas.domain.Persona entityToDomain(com.tragsa.cursocopilot.personas.entity.PersonaEntity personaEntity) {
		if (personaEntity == null) {
			return null;
		}
		com.tragsa.cursocopilot.personas.domain.Persona persona = new com.tragsa.cursocopilot.personas.domain.Persona();
		persona.setDni(personaEntity.getDni());
		persona.setNombre(personaEntity.getNombre());
		persona.setEdad(personaEntity.getEdad());
		persona.setEmail(personaEntity.getEmail());
		return persona;
	}
	//método que convierte un objeto Persona a un objeto PersonaEntity
	public com.tragsa.cursocopilot.personas.entity.PersonaEntity domainToEntity(com.tragsa.cursocopilot.personas.domain.Persona persona) {
		if (persona == null) {
			return null;
		}
		com.tragsa.cursocopilot.personas.entity.PersonaEntity personaEntity = new com.tragsa.cursocopilot.personas.entity.PersonaEntity();
		personaEntity.setDni(persona.getDni());
		personaEntity.setNombre(persona.getNombre());
		personaEntity.setEdad(persona.getEdad());
		personaEntity.setEmail(persona.getEmail());
		return personaEntity;
	}
}
