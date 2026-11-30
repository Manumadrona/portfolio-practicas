/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Menu;

import Agenda.Agenda;
import Contactos.Contactos;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Menu {
    private final Agenda agenda;
    private final Scanner sc;

    public Menu(Agenda agenda) {
        this.agenda = agenda;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarOpciones();
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    buscar();
                    break;
                case 2:
                    anadir();
                    break;
                case 3:
                    eliminar();
                    break;
                case 4:
                    modificar();
                    break;
                case 5:
                    listar();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void mostrarOpciones() {
        System.out.println();
        System.out.println("===== AGENDA DE CONTACTOS =====");
        System.out.println("1. Buscar contacto");
        System.out.println("2. Añadir contacto");
        System.out.println("3. Eliminar contacto");
        System.out.println("4. Modificar contacto");
        System.out.println("5. Listar contactos");
        System.out.println("0. Salir");
    }

    private void buscar() {
        String nombre = leerTexto("Nombre a buscar: ");
        Contactos c = agenda.buscarContacto(nombre);
        if (c != null) {
            System.out.println("Encontrado -> " + c);
        } else {
            System.out.println("No existe ningún contacto con ese nombre.");
        }
    }

    private void anadir() {
        String nombre = leerTexto("Nombre: ");
        String telefono = leerTexto("Teléfono: ");
        if (agenda.anadirContacto(new Contactos(nombre, telefono))) {
            System.out.println("Contacto añadido.");
        } else {
            System.out.println("Ya existe un contacto con ese nombre.");
        }
    }

    private void eliminar() {
        String nombre = leerTexto("Nombre del contacto a eliminar: ");
        if (agenda.eliminarContacto(nombre)) {
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("No existe ningún contacto con ese nombre.");
        }
    }

    private void modificar() {
        String nombre = leerTexto("Nombre del contacto a modificar: ");
        Contactos c = agenda.buscarContacto(nombre);
        if (c == null) {
            System.out.println("No existe ningún contacto con ese nombre.");
            return;
        }
        System.out.println("Datos actuales -> " + c);
        String nuevoNombre = leerTexto("Nuevo nombre (Enter para dejar igual): ", true);
        String nuevoTelefono = leerTexto("Nuevo teléfono (Enter para dejar igual): ", true);

        if (nuevoNombre.isEmpty()) {
            nuevoNombre = c.getNombre();
        }
        if (nuevoTelefono.isEmpty()) {
            nuevoTelefono = c.getTelefono();
        }

        if (agenda.modificarContacto(nombre, nuevoNombre, nuevoTelefono)) {
            System.out.println("Contacto modificado.");
        } else {
            System.out.println("No se pudo modificar: ya existe otro contacto con ese nombre.");
        }
    }

    private void listar() {
        if (agenda.estaVacia()) {
            System.out.println("La agenda está vacía.");
            return;
        }
        for (Contactos c : agenda.listarContactos()) {
            System.out.println(c);
        }
    }

    // ---------- Métodos auxiliares de lectura ----------

    private String leerTexto(String mensaje) {
        return leerTexto(mensaje, false);
    }

    private String leerTexto(String mensaje, boolean permitirVacio) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty() && !permitirVacio) {
                System.out.println("No puede estar vacío.");
            }
        } while (texto.isEmpty() && !permitirVacio);
        return texto;
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número.");
            }
        }
    }
}
