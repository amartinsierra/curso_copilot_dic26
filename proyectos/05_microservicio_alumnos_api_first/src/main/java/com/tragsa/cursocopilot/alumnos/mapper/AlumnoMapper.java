package com.tragsa.cursocopilot.alumnos.mapper;

import org.springframework.stereotype.Component;

@Component
public class AlumnoMapper {
	//método que convierte un objeto AlumnoEntity en un objeto Alumno del paquete domain
	public com.tragsa.cursocopilot.alumnos.domain.Alumno toDomain(com.tragsa.cursocopilot.alumnos.entity.AlumnoEntity entity) {
		if (entity == null) {
			return null;
		}
		com.tragsa.cursocopilot.alumnos.domain.Alumno domain = new com.tragsa.cursocopilot.alumnos.domain.Alumno();
		domain.setDni(entity.getDni());
		domain.setNombre(entity.getNombre());
		domain.setEmail(entity.getEmail());
		domain.setCurso(entity.getCurso());
		domain.setCalificacion(entity.getCalificacion());
		return domain;
	}
	//método que convierte un objeto Alumno del paquete domain en un objeto AlumnoEntity
	public com.tragsa.cursocopilot.alumnos.entity.AlumnoEntity toEntity(com.tragsa.cursocopilot.alumnos.domain.Alumno domain) {
		if (domain == null) {
			return null;
		}
		com.tragsa.cursocopilot.alumnos.entity.AlumnoEntity entity = new com.tragsa.cursocopilot.alumnos.entity.AlumnoEntity();
		entity.setDni(domain.getDni());
		entity.setNombre(domain.getNombre());
		entity.setEmail(domain.getEmail());
		entity.setCurso(domain.getCurso());
		entity.setCalificacion(domain.getCalificacion());
		return entity;
	}
}
