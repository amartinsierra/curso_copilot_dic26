
package com.tragsa.cursocopilot.alumnos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.tragsa.cursocopilot.alumnos.api.AlumnosApi;
import com.tragsa.cursocopilot.alumnos.domain.Alumno;
import com.tragsa.cursocopilot.alumnos.service.AlumnoService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
@RestController
public class AlumnoController implements AlumnosApi {
	
	private final AlumnoService alumnoService;

	public AlumnoController(AlumnoService alumnoService) {
		this.alumnoService = alumnoService;
	}

	@Override
	public ResponseEntity<Void> createAlumno(@Valid Alumno alumno) {
		//crea un nuevo alumno y devuelve un ResponseEntity con el código de estado 201 si se ha creado correctamente o 400 si el alumno ya existe
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		Alumno createdAlumno = alumnoService.createAlumno(alumno);
		if (createdAlumno != null) {
			return ResponseEntity.status(201).build();
		} else {
			return ResponseEntity.badRequest().build();
		}
	}

	@Override
	public ResponseEntity<Void> deleteAlumno(String dni) {
		//elimina un alumno y devuelve un ResponseEntity con el código de estado 200 si se ha eliminado correctamente o 404 si el alumno no existe
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		Alumno deletedAlumno = alumnoService.deleteAlumno(dni);
		if (deletedAlumno != null) {
			return ResponseEntity.ok().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@Override
	public ResponseEntity<List<Alumno>> getAllAlumnos() {
		return ResponseEntity.ok(alumnoService.getAllAlumnos());
	}

	@Override
	public ResponseEntity<Alumno> getAlumnoByDni(String dni) {
		//devuelve un ResponseEntity con el alumno correspondiente al DNI especificado o 404 si no existe
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		Alumno alumno = alumnoService.getAlumnoByDni(dni);
		if (alumno != null) {
			return ResponseEntity.ok(alumno);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@Override
	public ResponseEntity<List<Alumno>> getAlumnosByCurso(@NotNull @Valid String curso) {
		//devuelve un ResponseEntity con la lista de alumnos correspondientes al curso especificado o 404 si no existen
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		List<Alumno> alumnos = alumnoService.getAlumnosByCurso(curso);
		if (alumnos != null && !alumnos.isEmpty()) {
			return ResponseEntity.ok(alumnos);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@Override
	public ResponseEntity<List<String>> getCursos() {
		//devuelve un ResponseEntity con la lista de cursos disponibles
		//no utilices nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
		List<String> cursos = alumnoService.getCursos();
		if (cursos != null && !cursos.isEmpty()) {
			return ResponseEntity.ok(cursos);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
