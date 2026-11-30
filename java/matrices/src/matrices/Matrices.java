/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matrices;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Matrices {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // Scanner sirve para leer lo que escribe el usuario
        Scanner sc = new Scanner(System.in);

        // ===== DATOS QUE NOS DAN =====
        // Nombres de los alumnos (el tercero es null: no tiene nombre)
        String[] nombres = {"Ana", "Luis", null, "Sara", "Pablo"};

        // Notas de cada alumno (fila 0 = Ana, fila 1 = Luis, etc.)
        // Ojo: hay casillas null, textos raros y una fila entera null
        String[][] notas = {
            {"7", "8.5", "6", "9"},
            {"4", null, "3.5", "abc"},
            {"10", "9", "8", "7.5"},
            null,
            {"5", "12", "", "6"}
        };

        // ===== CONTADORES (todos empiezan en 0) =====
        int casillasNull = 0;        // casillas que son null
        int formatoIncorrecto = 0;   // textos que no son números ("abc", "")
        int fueraDeRango = 0;        // números menores que 0 o mayores que 10
        int filasSinDatos = 0;       // filas enteras que son null

        // ===== PARA GUARDAR EL MEJOR Y EL PEOR =====
        double mejorMedia = -1;      // empieza muy baja: cualquier media será mayor
        String mejorNombre = "";     // aquí guardaremos el nombre del mejor

        double peorMedia = 11;       // empieza muy alta: cualquier media será menor
        String peorNombre = "";      // aquí guardaremos el nombre del peor

        // ===== RECORRER LOS ALUMNOS UNO A UNO =====
        for (int i = 0; i < notas.length; i++) {

            // ----- PASO 1: EL NOMBRE -----
            String nombre = nombres[i];      // cogemos el nombre del alumno

            if (nombre == null) {            // si no tiene nombre...
                nombre = "Sin nombre";       // ...le ponemos "Sin nombre"
            }

            System.out.print(nombre + ": "); // lo mostramos

            // ----- PASO 2: ¿LA FILA EXISTE? -----
            if (notas[i] == null) {          // si la fila entera es null...
                System.out.println("Sin datos");
                filasSinDatos++;             // ...lo contamos
                continue;                    // ...y pasamos al siguiente alumno
            }

            // ----- PASO 3: RECORRER SUS NOTAS -----
            double suma = 0;                 // aquí sumaremos sus notas buenas
            int validas = 0;                 // aquí contaremos cuántas notas buenas tiene

            for (int j = 0; j < notas[i].length; j++) {

                String casilla = notas[i][j];    // cogemos la casilla

                // ¿La casilla es null?
                if (casilla == null) {
                    System.out.print("--- ");
                    casillasNull++;              // la contamos
                    continue;                    // y pasamos a la siguiente casilla
                }

                System.out.print(casilla + " "); // mostramos la casilla tal cual

                // Intentamos convertir el texto en número
                try {
                    double nota = Double.parseDouble(casilla);   // "8.5" → 8.5

                    // Si llegamos aquí, SÍ era un número. ¿Está entre 0 y 10?
                    if (nota >= 0 && nota <= 10) {
                        suma = suma + nota;      // la sumamos
                        validas++;               // contamos una nota buena más
                    } else {
                        fueraDeRango++;          // es un número, pero no vale (ej: 12)
                    }

                } catch (NumberFormatException e) {
                    // Si llegamos aquí, NO era un número ("abc" o "")
                    formatoIncorrecto++;
                }
            }

            // ----- PASO 4: LA MEDIA -----
            if (validas == 0) {                  // si no tiene ninguna nota buena...
                System.out.println("-> Sin notas válidas");
                continue;                        // ...no calculamos media
            }

            double media = suma / validas;       // dividimos entre las notas BUENAS, no entre 4
            System.out.printf("-> Media: %.2f%n", media);   // %.2f = 2 decimales

            // ----- PASO 5: ¿ES EL MEJOR O EL PEOR? -----
            if (media > mejorMedia) {            // si su media es mayor que la mejor...
                mejorMedia = media;              // ...él es el nuevo mejor
                mejorNombre = nombre;
            }

            if (media < peorMedia) {             // si su media es menor que la peor...
                peorMedia = media;               // ...él es el nuevo peor
                peorNombre = nombre;
            }
        }

        // ===== MOSTRAR EL RESUMEN =====
        System.out.println();
        System.out.println("Casillas null: " + casillasNull);
        System.out.println("Formato incorrecto: " + formatoIncorrecto);
        System.out.println("Fuera de rango: " + fueraDeRango);
        System.out.println("Filas sin datos: " + filasSinDatos);
        System.out.println();
        System.out.printf("Mejor alumno: %s con %.2f%n", mejorNombre, mejorMedia);  // %s = texto
        System.out.printf("Peor alumno: %s con %.2f%n", peorNombre, peorMedia);

        // ===== CONSULTA POR TECLADO =====
        // Pedir la fila
        System.out.print("\nDime una fila: ");
        while (!sc.hasNextInt()) {               // mientras NO escriba un número entero...
            System.out.print("Tiene que ser un número. Dime una fila: ");
            sc.next();                           // ...borramos lo que escribió mal
        }
        int fila = sc.nextInt();                 // ahora sí es un número: lo guardamos

        // Pedir la columna (igual que la fila)
        System.out.print("Dime una columna: ");
        while (!sc.hasNextInt()) {
            System.out.print("Tiene que ser un número. Dime una columna: ");
            sc.next();
        }
        int columna = sc.nextInt();

        // Comprobar paso a paso, de una en una
        if (fila < 0 || fila >= notas.length) {                  // ¿la fila existe?
            System.out.println("Posición no válida");
        } else if (notas[fila] == null) {                        // ¿la fila es null?
            System.out.println("Posición no válida");
        } else if (columna < 0 || columna >= notas[fila].length) {   // ¿la columna existe?
            System.out.println("Posición no válida");
        } else if (notas[fila][columna] == null) {               // ¿la casilla es null?
            System.out.println("Casilla vacía");
        } else {                                                 // si todo está bien...
            System.out.println("Valor: " + notas[fila][columna]);
        }

        sc.close();   // cerramos el Scanner
    }
}
