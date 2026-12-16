package com.tragsa.cursocopilot.microestudiantes.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.tragsa.cursocopilot.microestudiantes.domain.Estudiante;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final RestClient restClient;

    public EstudianteServiceImpl(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public List<Estudiante> estudiantesPorRangoCalificacion(double calificacionMinima,
            double calificacionMaxima) {
        Estudiante[] estudiantes = restClient.get()
                .uri("/alumnos")
                .retrieve()
                .body(Estudiante[].class);

        if (estudiantes == null) {
            return List.of();
        }

        return Arrays.stream(estudiantes)
                .filter(estudiante -> estudiante.getCalificacion() >= calificacionMinima
                        && estudiante.getCalificacion() <= calificacionMaxima)
                .toList();
    }

    @Override
    public void guardarEstudiante(Estudiante estudiante) {
        try {
            restClient.post()
                    .uri("/alumnos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(estudiante)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException exception) {
            throw new RuntimeException("No se pudo dar de alta el estudiante", exception);
        }
    }
}
