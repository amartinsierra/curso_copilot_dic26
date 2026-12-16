package com.tragsa.cursocopilot.microlibros.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tragsa.cursocopilot.microlibros.dto.LibroDto;
import com.tragsa.cursocopilot.microlibros.service.LibrosService;

@RestController
@RequestMapping("/libros")
public class LibrosController {

    private final LibrosService librosService;

    public LibrosController(LibrosService librosService) {
        this.librosService = librosService;
    }

    @GetMapping
    public ResponseEntity<List<LibroDto>> obtenerTodos() {
        return ResponseEntity.ok(librosService.obtenerTodos());
    }

    @GetMapping("/rango-precio")
    public ResponseEntity<List<LibroDto>> obtenerPorRangoPrecio(
            @RequestParam("precioMinimo") Double precioMinimo,
            @RequestParam("precioMaximo") Double precioMaximo) {
        return ResponseEntity.ok(librosService.obtenerPorRangoPrecio(precioMinimo, precioMaximo));
    }

    @PostMapping
    public ResponseEntity<LibroDto> alta(@RequestBody LibroDto libroDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(librosService.alta(libroDto));
    }

    @DeleteMapping("/{isbn}")
    public ResponseEntity<LibroDto> eliminarPorIsbn(@PathVariable("isbn") Long isbn) {
        LibroDto libroEliminado = librosService.eliminarPorIsbn(isbn);
        if (libroEliminado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(libroEliminado);
    }
}
