package com.tragsa.cursocopilot.personas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tragsa.cursocopilot.personas.entity.PersonaEntity;

public interface PersonaRepository extends JpaRepository<PersonaEntity, String> {
	//método para obtener lista de personas por rango de edad
	List<PersonaEntity> findByEdadBetween(int edadMin, int edadMax);
	//método que devuelva la media de edad de todas las personas
	//utiliza la anotación @Query para definir la consulta SQL que calcule la media de edad
	@org.springframework.data.jpa.repository.Query("SELECT AVG(p.edad) FROM PersonaEntity p")
	Double obtenerMediaEdad();
}
