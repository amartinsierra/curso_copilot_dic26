package com.tragsa.cursocopilot.alumnos.repository;

public interface AlumnoRepository extends org.springframework.data.jpa.repository.JpaRepository<com.tragsa.cursocopilot.alumnos.entity.AlumnoEntity, String> {
	//método que devuelve lista de alumnos por curso. No utilices
	//nombres cualificados para las clases e interfaces, importa las clases necesarias para que el código sea más legible
	java.util.List<com.tragsa.cursocopilot.alumnos.entity.AlumnoEntity> findByCurso(String curso);
	//método que devuelve la lista de cursos
	@org.springframework.data.jpa.repository.Query("SELECT DISTINCT a.curso FROM AlumnoEntity a")
	java.util.List<String> findDistinctCursos();
	
}
