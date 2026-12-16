package com.tragsa.cursocopilot.microlibros.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tragsa.cursocopilot.microlibros.entity.LibroEntity;

@Repository
public interface LibrosRepository extends JpaRepository<LibroEntity, Long> {

    List<LibroEntity> findByPrecioBetween(Double precioMinimo, Double precioMaximo);
}
