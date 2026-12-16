package com.tragsa.cursocopilot.microlibros.dto;

public record LibroDto(
        Long isbn,
        String titulo,
        String tematica,
        Double precio) {
}
