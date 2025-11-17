package com.mycompany.gestionestudiantes;

public abstract class Estudiante implements Evaluable {

    protected String nombre;
    protected String codigo;
    protected Curso curso;

    public Estudiante(String nombre, String codigo, Curso curso) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.curso = curso;
    }

    public String getNombre() { 
        return nombre; 
    }

    public String getCodigo() { 
        return codigo; 
    }

    public Curso getCurso() { 
        return curso; 
    }

    public abstract double calcularMensualidad();

    @Override
    public void evaluar() {
        System.out.println(nombre + " está siendo evaluado.");
    }
}
