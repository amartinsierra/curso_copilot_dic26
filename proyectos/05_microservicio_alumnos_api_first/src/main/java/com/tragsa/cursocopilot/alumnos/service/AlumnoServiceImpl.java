package com.tragsa.cursocopilot.alumnos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tragsa.cursocopilot.alumnos.domain.Alumno;
@Service
public class AlumnoServiceImpl implements AlumnoService {
	
	private final com.tragsa.cursocopilot.alumnos.repository.AlumnoRepository alumnoRepository;
	private final com.tragsa.cursocopilot.alumnos.mapper.AlumnoMapper alumnoMapper;

	public AlumnoServiceImpl(com.tragsa.cursocopilot.alumnos.repository.AlumnoRepository alumnoRepository,
			com.tragsa.cursocopilot.alumnos.mapper.AlumnoMapper alumnoMapper) {
		this.alumnoRepository = alumnoRepository;
		this.alumnoMapper = alumnoMapper;
	}

	@Override
	public List<Alumno> getAllAlumnos() {
		//devuelve la lista de todos los alumnos en formato Alumno del paquete domain
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		//utiliza programación funcional
		return alumnoRepository.findAll().stream()
				.map(alumnoMapper::toDomain)
				.toList();
	}

	@Override
	public Alumno getAlumnoByDni(String dni) {
		//devuelve el alumno con el dni especificado en formato Alumno del paquete domain
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		return alumnoRepository.findById(dni)
				.map(alumnoMapper::toDomain)
				.orElse(null);
	}

	@Override
	public List<Alumno> getAlumnosByCurso(String curso) {
		//devuelve la lista de alumnos del curso especificado en formato Alumno del paquete domain
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		return alumnoRepository.findByCurso(curso).stream()
				.map(alumnoMapper::toDomain)
				.toList();
	}

	@Override
	public Alumno createAlumno(Alumno alumno) {
		//añade un nuevo alumno si el dni no existe en la base de datos y devuelve el alumno creado en formato Alumno del paquete domain
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		if (alumnoRepository.existsById(alumno.getDni())) {
			return null;
		}
		com.tragsa.cursocopilot.alumnos.entity.AlumnoEntity entity = alumnoMapper.toEntity(alumno);
		entity = alumnoRepository.save(entity);
		return alumnoMapper.toDomain(entity);
		
	}

	@Override
	public Alumno deleteAlumno(String dni) {
		//elimina el alumno si existe el dni en la base de datos y devuelve el alumno eliminado en formato Alumno del paquete domain
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		return alumnoRepository.findById(dni)
				.map(entity -> {
					alumnoRepository.delete(entity);
					return alumnoMapper.toDomain(entity);
				})
				.orElse(null);
	}

	@Override
	public List<String> getCursos() {
		//devuelve la lista de cursos disponibles en formato String
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		return alumnoRepository.findDistinctCursos();
	}

}
