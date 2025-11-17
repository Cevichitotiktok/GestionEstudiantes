package com.mycompany.gestionestudiantes;

public class EstudianteRegular extends Estudiante {

    public EstudianteRegular(String nombre, String codigo, Curso curso) {
        super(nombre, codigo, curso);
    }

    @Override
    public double calcularMensualidad() {
        return 450;
    }
}
