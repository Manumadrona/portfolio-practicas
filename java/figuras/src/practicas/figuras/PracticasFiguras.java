/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicas.figuras;

/**
 *
 * @author Usuario
 */
public class PracticasFiguras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n = 7;
        int n2 = 3;
        rectangulo(n2, n);
        System.out.println(" ");
        triangulo(n);
        System.out.println(" ");
        cuadrado(n);
        System.out.println(" ");
        trianguloNumerico(n);
        System.out.println(" ");
        trianguloInvertido(n);
        System.out.println(" ");
        piramide(n);
        System.out.println(" ");
        piramideNumerica(n);
    }

    public static void cuadrado(int n) {
        for (int filas = 0; filas < n; filas++) {
            char valor = '*';
            int vecespintadas = n;
            for (int i = 0; i < n; i++) {
                System.out.print(valor + " ");
            }
            System.out.println(" ");
        }
    }

    public static void rectangulo(int ancho, int largo) {
        int totalfilas = ancho;
        int totalcolumnas = largo;
        for (int filas = 0; filas < totalfilas; filas++) {
            for (int columnas = 0; columnas < totalcolumnas; columnas++) {
                if (filas == 0 || filas == (totalfilas - 1) || columnas == 0 || columnas == (totalcolumnas - 1)) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println(" ");
        }

    }

    public static void triangulo(int n) {
        int totalfilas = n;
        for (int filas = 0; filas < totalfilas; filas++) {
            char valor = '*';
            int elementos = filas + 1;
            for (int i = 0; i < elementos; i++) {
                System.out.print(valor + " ");
            }
            System.out.println(" ");
        }
    }

    public static void trianguloNumerico(int n) {
        int totalfilas = n;
        int contador = 1;
        for (int filas = 0; filas < totalfilas; filas++) {

            int elementos = (filas) + 1;
            for (int i = 0; i < elementos; i++) {
                System.out.print(i + 1);
            }
            System.out.println(" ");
            contador++;
        }
    }

    public static void trianguloInvertido(int n) {
        int totalFilas = n;
        int descontador = totalFilas;
        for (int filas = 0; filas < totalFilas; filas++) {
            int valor = totalFilas - filas;
            int elementos = descontador--;
            for (int i = 0; i < elementos; i++) {
                System.out.print(valor + " ");
            }
            System.out.println(" ");

        }
    }

    public static void piramide(int n) {
        int totalfilas = n;
        for (int filas = 0; filas < totalfilas; filas++) {
            char valor = '*';
            int espacios = (n - (filas + 1)) * 2;
            int elementos = ((filas + 1) * 2) - 1;
            for (int i = 0; i < espacios; i++) {
                System.out.print(" ");
            }
            for (int i = 0; i < elementos; i++) {
                System.out.print(valor + " ");
            }
            System.out.println("");
        }
    }

    public static void piramideNumerica(int n) {
        // Validación
        if (n < 1 || n > 9) {
            System.out.println("N debe estar entre 1 y 9.");
            return;
        }

        for (int filas = 0; filas < n; filas++) {
            int maximo = filas + 1;              // número del centro: 1, 2, 3...
            int espacios = (n - maximo) * 2;     // igual que en la pirámide

            // espacios iniciales
            for (int i = 0; i < espacios; i++) {
                System.out.print(" ");
            }
            // sube: de 1 hasta el máximo
            for (int i = 1; i <= maximo; i++) {
                System.out.print(i + " ");
            }
            // baja: desde máximo - 1 hasta 1 (con i--)
            for (int i = maximo - 1; i >= 1; i--) {
                System.out.print(i + " ");
            }
            System.out.println();

        }

    }

    public static void rombo(int n) {
        
    int filastotal = (n*2)-1; 
        for (int filas = 1; filas < filastotal; filas++) {
            char valor = '*'; 
            for (int i = 0; i < n - filas; i++) {
                System.out.print(" ");
            }
            for (int i = 0; i < 2 *filas -1 ; i++) {
                System.out.print(valor);
            }
        }
        System.out.println("");
    }
}
