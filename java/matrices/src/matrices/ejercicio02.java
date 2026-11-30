/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matrices;

import java.util.Random;

/**
 *
 * @author Usuario
 */
public class ejercicio02 {

    public static void main(String[] args) {
        Random rd = new Random();
        int[][] matriz = new int[5][5];
        int suma = 0; 
        double media = 0; 
        for (int filas = 0; filas < matriz.length; filas++) {
            for (int columnas = 0; columnas < matriz[filas].length; columnas++) {
                matriz[filas][columnas] = rd.nextInt(100);
            }
        }
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
                suma += matriz[i][j]; 
               
            }
            System.out.println("");
        }
        int totalElementos = matriz.length * matriz[0].length; 
        media = suma / totalElementos; 
        System.out.println("La suma es " + suma );
        System.out.println( media);
    }
}

