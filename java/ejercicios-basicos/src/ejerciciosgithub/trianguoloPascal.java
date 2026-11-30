/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosgithub;

/**
 *
 * @author Usuario
 */
public class trianguoloPascal {
    public static void main(String[] args) {
        int n = 8; 
         int[][] t = new int[n][n];
    for (int i = 0; i < n; i++) {
        for (int k = 0; k < n - i - 1; k++) {   // espacios para centrar
            System.out.print(" ");
        }
        for (int j = 0; j <= i; j++) {
            if (j == 0 || j == i) {
                t[i][j] = 1;                    // bordes
            } else {
                t[i][j] = t[i-1][j-1] + t[i-1][j];  // suma de los dos de arriba
            }
            System.out.print(t[i][j] + " ");
        }
        System.out.println();
    }
    }
}
