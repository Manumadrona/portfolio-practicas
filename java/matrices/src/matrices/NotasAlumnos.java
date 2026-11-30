/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrices;
import java.util.Random;
import java.util.Scanner;

import java.util.Random;

public class NotasAlumnos {

    public static void main(String[] args) {

        // Random sirve para generar números al azar
        Random rd = new Random();

        // Matriz de 5 filas (5 alumnos) y 7 columnas:
        // columna 0 = número del alumno
        // columnas 1, 2, 3, 4, 5 y 6 = sus 6 notas
        int[][] alumnos = new int[5][7];

        // ---------- PASO 1: RELLENAR LA MATRIZ ----------
        for (int i = 0; i < 5; i++) {          // i recorre las filas (los alumnos)

            alumnos[i][0] = i + 1;             // en la columna 0 guardamos el número: 1, 2, 3, 4, 5

            for (int j = 1; j < 7; j++) {      // j recorre las columnas de las notas (de la 1 a la 6)
                alumnos[i][j] = rd.nextInt(11);   // nota al azar entre 0 y 10
            }
        }

        // ---------- PASO 2: PREPARAR LAS VARIABLES ----------
        int aprobados = 0;        // contador de aprobados, empieza en 0
        int suspensos = 0;        // contador de suspensos, empieza en 0

        double mejorMedia = -1;   // empieza muy baja para que cualquier media sea mayor
        int mejorAlumno = 0;      // aquí guardaremos el número del mejor alumno

        double peorMedia = 11;    // empieza muy alta para que cualquier media sea menor
        int peorAlumno = 0;       // aquí guardaremos el número del peor alumno

        // ---------- PASO 3: RECORRER CADA ALUMNO ----------
        for (int i = 0; i < 5; i++) {

            // 3.1 Mostrar el número del alumno
            System.out.print("Alumno " + alumnos[i][0] + ": ");

            // 3.2 Sumar sus 6 notas y mostrarlas
            int suma = 0;                      // la suma vuelve a 0 con cada alumno
            for (int j = 1; j < 7; j++) {
                System.out.print(alumnos[i][j] + " ");
                suma = suma + alumnos[i][j];
            }

            // 3.3 Calcular la media
            double media = (double) suma / 6;

            // 3.4 Mostrar la media con 2 decimales
            System.out.printf("-> Media: %.2f", media);

            // 3.5 ¿Aprobado o suspenso?
            if (media >= 5) {
                System.out.println(" APROBADO");
                aprobados++;                   // sumamos 1 a los aprobados
            } else {
                System.out.println(" SUSPENSO");
                suspensos++;                   // sumamos 1 a los suspensos
            }

            // 3.6 ¿Es el mejor hasta ahora?
            if (media > mejorMedia) {
                mejorMedia = media;
                mejorAlumno = alumnos[i][0];
            }

            // 3.7 ¿Es el peor hasta ahora?
            if (media < peorMedia) {
                peorMedia = media;
                peorAlumno = alumnos[i][0];
            }
        }

        // ---------- PASO 4: MOSTRAR RESULTADOS ----------
        System.out.println();
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Suspensos: " + suspensos);
        System.out.printf("Mejor alumno: %d con media %.2f%n", mejorAlumno, mejorMedia);
        System.out.printf("Peor alumno: %d con media %.2f%n", peorAlumno, peorMedia);
    }
}