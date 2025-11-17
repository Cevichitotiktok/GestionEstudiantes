package com.mycompany.gestionestudiantes;

public class GestionEstudiantes {

    public static void main(String[] args) {

        // Crear cursos
        Curso cursoMatematica = new Curso("Matemática", "MAT101");
        Curso cursoComunicacion = new Curso("Comunicación", "COM202");

        // Crear estudiantes
        Estudiante e1 = new EstudianteRegular("Carlos Pérez", "A001", cursoMatematica);
        Estudiante e2 = new EstudianteBecado("Ana Torres", "A002", cursoComunicacion, 50);

        // Mostrar información de cada estudiante
        System.out.println("=== Información de Estudiantes ===");
        mostrarInfo(e1);
        System.out.println();
        mostrarInfo(e2);

        // Evaluar
        System.out.println("\n=== Evaluando estudiantes ===");
        e1.evaluar();
        e2.evaluar();
    }

    // Método auxiliar
    public static void mostrarInfo(Estudiante estudiante) {
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.println("Código: " + estudiante.getCodigo());
        System.out.println("Curso: " + estudiante.getCurso().getNombre());
        System.out.println("Mensualidad: S/" + estudiante.calcularMensualidad());
    }
}
