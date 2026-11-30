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
public class ejercicio03 {

    public static void main(String[] args) {

        Random rd = new Random();
        int[][] matriz = new int[6][6];
        int sumaPares = 0; 
        int sumaImpares = 0; 
        double media = 0;
        for (int filas = 0; filas < matriz.length; filas++) {
            for (int columnas = 0; columnas < matriz[filas].length; columnas++) {
                matriz[filas][columnas] = rd.nextInt(50)+1;
            }
        }
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
                if (matriz[i][j] % 2 == 0) {
                    sumaPares ++; 
                }else{
                    sumaImpares++; 
                }
            }
            System.out.println("");
        }
        System.out.println(" hay " + sumaImpares + " impares");
        System.out.println(" hay " + sumaPares + " pares");
    }
}
