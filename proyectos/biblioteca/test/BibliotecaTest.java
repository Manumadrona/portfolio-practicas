import biblioteca.Biblioteca;
import biblioteca.Libro;

/** Pruebas sin librerías externas: se ejecutan como un programa normal. */
public class BibliotecaTest {

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro libro = new Libro("1", "La Regenta", "Leopoldo Alas");

        comprobar(b.anadir(libro), "añade un libro");
        comprobar(!b.anadir(libro), "rechaza un ISBN repetido");
        comprobar(b.buscar("regen").size() == 1, "busca por título");
        comprobar(b.buscar("ALAS").size() == 1, "busca por autor sin mirar mayúsculas");
        comprobar(b.buscar("nada").isEmpty(), "no inventa resultados");

        b.prestar("1", "Ana");
        comprobar(!libro.estaDisponible(), "presta un libro");
        comprobar(falla(() -> b.prestar("1", "Luis")), "no presta dos veces");

        b.devolver("1");
        comprobar(libro.estaDisponible(), "devuelve un libro");
        comprobar(falla(() -> b.devolver("1")), "no devuelve lo que no está prestado");
        comprobar(falla(() -> b.prestar("999", "Ana")), "avisa si el ISBN no existe");
        comprobar(falla(() -> new Libro("", "x", "y")), "exige todos los datos");

        System.out.println("Todas las pruebas correctas.");
    }

    private static boolean falla(Runnable accion) {
        try {
            accion.run();
            return false;
        } catch (IllegalArgumentException | IllegalStateException e) {
            return true;
        }
    }

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) {
            throw new AssertionError("Falla: " + nombre);
        }
        System.out.println("OK  " + nombre);
    }
}
