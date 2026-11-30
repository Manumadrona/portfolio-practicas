/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosgithub;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class cajaFuerte {
    public static void main(String[] args) {
        Random r = new Random(); 
        Scanner sc = new Scanner(System.in);
        int contador = 0; 
        int combinacion = 0;
        combinacion = r.nextInt(4); 
        int numero = 0; 
        boolean acierto = false; 
        
        while (contador < 4 && !acierto) {  
            System.out.println("intoduce numero");
            numero = sc.nextInt(); 
            if (combinacion == numero ) {
                System.out.println("HAs ganado");
                acierto = true;      
            }else{System.out.println("incorrecto");}
            contador ++; 
        }
    }
}
