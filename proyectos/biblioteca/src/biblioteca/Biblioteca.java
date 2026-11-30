package biblioteca;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Reglas de la biblioteca. No lee ni escribe en consola, así se puede probar. */
public class Biblioteca {

    // La clave es el ISBN: no se repite y la búsqueda es directa.
    private final Map<String, Libro> libros = new LinkedHashMap<>();

    /** Devuelve false si ya había un libro con ese ISBN. */
    public boolean anadir(Libro libro) {
        return libros.putIfAbsent(libro.getIsbn(), libro) == null;
    }

    /** Busca por una parte del título o del autor, sin distinguir mayúsculas. */
    public List<Libro> buscar(String texto) {
        String buscado = texto.trim().toLowerCase();
        List<Libro> encontrados = new ArrayList<>();
        for (Libro libro : libros.values()) {
            if (libro.getTitulo().toLowerCase().contains(buscado)
                    || libro.getAutor().toLowerCase().contains(buscado)) {
                encontrados.add(libro);
            }
        }
        return encontrados;
    }

    public void prestar(String isbn, String persona) {
        obtener(isbn).prestar(persona);
    }

    public void devolver(String isbn) {
        obtener(isbn).devolver();
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    private Libro obtener(String isbn) {
        Libro libro = libros.get(isbn.trim());
        if (libro == null) {
            throw new IllegalArgumentException("No existe ningún libro con ese ISBN");
        }
        return libro;
    }
}
