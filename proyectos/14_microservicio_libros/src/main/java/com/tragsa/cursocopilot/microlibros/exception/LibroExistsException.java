package com.tragsa.cursocopilot.microlibros.exception;

public class LibroExistsException extends RuntimeException {

    public LibroExistsException(Long isbn) {
        super("Ya existe un libro con el ISBN: " + isbn);
    }
}
