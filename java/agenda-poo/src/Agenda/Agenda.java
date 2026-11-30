/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Agenda;

import Contactos.Contactos;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class Agenda {
        private final List<Contactos> contactos;

    public Agenda() {
        this.contactos = new ArrayList<>();
    }

    /** Busca un contacto por nombre (sin distinguir mayúsculas). Devuelve null si no existe. */
    public Contactos buscarContacto(String nombre) {
        for (Contactos c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    /** Añade un contacto si no existe otro con el mismo nombre. */
    public boolean anadirContacto(Contactos contacto) {
        if (buscarContacto(contacto.getNombre()) != null) {
            return false;
        }
        contactos.add(contacto);
        return true;
    }

    /** Elimina el contacto con ese nombre. */
    public boolean eliminarContacto(String nombre) {
        Contactos c = buscarContacto(nombre);
        if (c == null) {
            return false;
        }
        contactos.remove(c);
        return true;
    }

    /** Modifica el nombre y el teléfono de un contacto existente. */
    public boolean modificarContacto(String nombreActual, String nuevoNombre, String nuevoTelefono) {
        Contactos c = buscarContacto(nombreActual);
        if (c == null) {
            return false;
        }
        // Si cambia el nombre, comprobamos que el nuevo no esté ya ocupado por otro contacto
        Contactos otro = buscarContacto(nuevoNombre);
        if (otro != null && otro != c) {
            return false;
        }
        c.setNombre(nuevoNombre);
        c.setTelefono(nuevoTelefono);
        return true;
    }

    /** Devuelve una copia de la lista para no exponer la interna. */
    public List<Contactos> listarContactos() {
        return new ArrayList<>(contactos);
    }

    public boolean estaVacia() {
        return contactos.isEmpty();
    }
}
