package com.tragsa.cursocopilot.microestudiantes.domain;

public class Estudiante {

    private String dni;
    private String nombre;
    private String email;
    private String curso;
    private double calificacion;

    public Estudiante() {
    }

    public Estudiante(String dni, String nombre, String email, String curso, double calificacion) {
        this.dni = dni;
        this.nombre = nombre;
        this.email = email;
        this.curso = curso;
        this.calificacion = calificacion;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public Double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }
}
