package com.mycompany.gestionestudiantes;

public class EstudianteBecado extends Estudiante {

    private double porcentajeBeca;

    public EstudianteBecado(String nombre, String codigo, Curso curso, double porcentajeBeca) {
        super(nombre, codigo, curso);
        this.porcentajeBeca = porcentajeBeca;
    }

    @Override
    public double calcularMensualidad() {
        double base = 450;
        return base - (base * porcentajeBeca / 100);
    }
}
