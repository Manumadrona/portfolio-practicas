package biblioteca;

import java.util.List;
import java.util.Scanner;

/** Menú de consola. */
public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.anadir(new Libro("978-1", "Don Quijote de la Mancha", "Miguel de Cervantes"));
        biblioteca.anadir(new Libro("978-2", "La Regenta", "Leopoldo Alas"));

        String opcion;
        do {
            System.out.println("\n1. Listar  2. Buscar  3. Añadir  4. Prestar  5. Devolver  0. Salir");
            opcion = leer("Opción: ");
            try {
                switch (opcion) {
                    case "1":
                        mostrar(biblioteca.listar());
                        break;
                    case "2":
                        mostrar(biblioteca.buscar(leer("Título o autor: ")));
                        break;
                    case "3":
                        Libro nuevo = new Libro(leer("ISBN: "), leer("Título: "), leer("Autor: "));
                        System.out.println(biblioteca.anadir(nuevo) ? "Añadido." : "Ese ISBN ya existe.");
                        break;
                    case "4":
                        biblioteca.prestar(leer("ISBN: "), leer("¿A quién?: "));
                        System.out.println("Préstamo registrado.");
                        break;
                    case "5":
                        biblioteca.devolver(leer("ISBN: "));
                        System.out.println("Devolución registrada.");
                        break;
                    case "0":
                        System.out.println("Hasta luego.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (!opcion.equals("0"));
    }

    private static String leer(String mensaje) {
        System.out.print(mensaje);
        // Si se cierra la entrada, salimos del menú en lugar de fallar.
        return sc.hasNextLine() ? sc.nextLine().trim() : "0";
    }

    private static void mostrar(List<Libro> libros) {
        if (libros.isEmpty()) {
            System.out.println("No hay resultados.");
        }
        libros.forEach(System.out::println);
    }
}
