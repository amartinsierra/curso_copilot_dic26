package com.tragsa.cursocopilot.microestudiantes.service;

import java.util.List;

import com.tragsa.cursocopilot.microestudiantes.domain.Estudiante;

public interface EstudianteService {
	List<Estudiante> estudiantesPorRangoCalificacion(double calificacionMinima, double calificacionMaxima);
	void guardarEstudiante(Estudiante estudiante);
}
