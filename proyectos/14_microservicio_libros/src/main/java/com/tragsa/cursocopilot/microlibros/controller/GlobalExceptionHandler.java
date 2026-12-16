package com.tragsa.cursocopilot.microlibros.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.tragsa.cursocopilot.microlibros.exception.LibroExistsException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LibroExistsException.class)
    public ResponseEntity<Void> handleLibroExistsException(LibroExistsException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
}
