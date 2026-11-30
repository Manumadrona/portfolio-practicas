/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tableroajedrez;

/**
 *
 * @author Usuario
 */
public class Tablero {
     public static final String ANSI_BLACK_BACKGROUND = "\u001B[40m"; // Fondo Negro
    public static final String ANSI_WHITE_BACKGROUND = "\u001B[47m"; // Fondo Blanco
    public static final String ANSI_RESET = "\u001B[0m";             // Reset

    /** Tabla estática que guarda la pieza de cada casilla ("  " = vacía). */
    public static String[][] tablero = new String[8][8];

    /**
     * Constructor: limpia todas las casillas y coloca una pieza.
     *
     * @param fila    fila de la pieza (0-7)
     * @param columna columna de la pieza (0-7)
     * @param pieza   pieza con dos letras, por ejemplo "Rb" (Rey Blanco)
     */
    public Tablero(int fila, int columna, String pieza) {
        if (fila < 0 || fila > 7 || columna < 0 || columna > 7) {
            throw new IllegalArgumentException("Coordenadas fuera del tablero");
        }
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                tablero[i][j] = "  ";
            }
        }
        tablero[fila][columna] = pieza;
    }

    /**
     * Pinta el tablero con las piezas que contiene.
     */
    public static void pintaTablero() {
        boolean alternar = false; // Comenzamos con blanco en las columnas pares
        System.out.println("__________________"); // Margen superior
        for (int i = 0; i < 8; i++) { // Recorremos las filas
            System.out.print("|"); // Margen izquierdo
            for (int j = 0; j < 8; j++) { // Recorremos las columnas
                if ((j % 2 == 0) ^ alternar) { // Operación XOR
                    System.out.print(ANSI_BLACK_BACKGROUND + tablero[i][j] + ANSI_RESET);
                } else {
                    System.out.print(ANSI_WHITE_BACKGROUND + tablero[i][j] + ANSI_RESET);
                }
            }
            System.out.println("|"); // Margen derecho
            alternar = !alternar;
        }
        System.out.println("‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾"); // Margen inferior
    }

    /**
     * Coloca una Dama y comprueba si da jaque al Rey del otro color.
     *
     * @param fila    fila de la Dama (0-7)
     * @param columna columna de la Dama (0-7)
     * @param dama    "Db" (Dama Blanca) o "Dn" (Dama Negra)
     * @return true si hay jaque, false si no
     * @throws IllegalArgumentException si la casilla ya está ocupada
     */
    public boolean jaqueDama(int fila, int columna, String dama) {
        if (fila < 0 || fila > 7 || columna < 0 || columna > 7) {
            throw new IllegalArgumentException("Coordenadas fuera del tablero");
        }
        if (!tablero[fila][columna].equals("  ")) {
            throw new IllegalArgumentException("Ya hay una pieza en esa casilla");
        }

        tablero[fila][columna] = dama;

        // La Dama Negra ataca al Rey Blanco y la Dama Blanca al Rey Negro
        String rey;
        if (dama.equals("Dn")) {
            rey = "Rb";
        } else {
            rey = "Rn";
        }

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (tablero[i][j].equals(rey)) {
                    // Misma fila, misma columna o misma diagonal
                    if (i == fila || j == columna
                            || Math.abs(i - fila) == Math.abs(j - columna)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Marca con un asterisco todas las casillas a las que puede ir el Alfil.
     *
     * @param fila    fila del Alfil (0-7)
     * @param columna columna del Alfil (0-7)
     */
    public void movimientoAlfil(int fila, int columna) {
        if (fila < 0 || fila > 7 || columna < 0 || columna > 7) {
            throw new IllegalArgumentException("Coordenadas fuera del tablero");
        }
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                // Si está en la misma diagonal y la casilla está vacía
                if (Math.abs(i - fila) == Math.abs(j - columna) && tablero[i][j].equals("  ")) {
                    tablero[i][j] = " *";
                }
            }
        }
    }
}
