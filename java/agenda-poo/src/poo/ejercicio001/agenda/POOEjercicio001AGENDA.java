/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo.ejercicio001.agenda;

import Agenda.Agenda;
import Menu.Menu;

/**
 *
 * @author Usuario
 */
public class POOEjercicio001AGENDA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Agenda agenda = new Agenda();
        Menu menu = new Menu(agenda);
        menu.iniciar();
    }

}
