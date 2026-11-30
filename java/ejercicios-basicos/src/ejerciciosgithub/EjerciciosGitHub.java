/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciosgithub;

/**
 *
 * @author Usuario
 */
public class EjerciciosGitHub {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Introduce un numero");
        int n = 28; 
        int contador = 0; 
        for (int i = n; i >= 1; i--) {
            if (esPrimo(i)) {
                System.out.println(i + "es primo ");
                contador ++; 
            }
        }
        System.out.println("contador ="+contador);
    }
    public static boolean esPrimo (int num){
        if (num < 2  ) {
            return false; 
        }for (int i = 2; i < num; i++) {
            if (num % i == 0) {
            return false; 
        }
        }
        return true; 
    }
    
}
