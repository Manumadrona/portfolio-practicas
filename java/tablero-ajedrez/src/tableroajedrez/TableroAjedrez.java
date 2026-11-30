/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tableroajedrez;

/**
 *
 * @author Usuario
 */
public class TableroAjedrez {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Prueba 1: Rey Blanco y Dama Negra
        try {
            Tablero t1 = new Tablero(7, 4, "Rb");
            boolean jaque = t1.jaqueDama(3, 0, "Dn");
            Tablero.pintaTablero();
            if (jaque) {
                System.out.println("¡JAQUE! La Dama Negra amenaza al Rey Blanco.");
            } else {
                System.out.println("No hay jaque.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();

        // Prueba 2: Alfil Negro y sus movimientos
        try {
            Tablero t2 = new Tablero(2, 5, "An");
            t2.movimientoAlfil(2, 5);
            Tablero.pintaTablero();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
    }
    
}


