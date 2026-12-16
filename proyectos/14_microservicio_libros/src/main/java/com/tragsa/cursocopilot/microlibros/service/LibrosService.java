package com.tragsa.cursocopilot.microlibros.service;

import java.util.List;

import com.tragsa.cursocopilot.microlibros.dto.LibroDto;

public interface LibrosService {

    List<LibroDto> obtenerTodos();

    List<LibroDto> obtenerPorRangoPrecio(Double precioMinimo, Double precioMaximo);

    LibroDto alta(LibroDto libroDto);

    LibroDto eliminarPorIsbn(Long isbn);
}
