package biblioteca;

/** Un libro del catálogo. Solo cambia su estado: disponible o prestado. */
public class Libro {

    private final String isbn;
    private final String titulo;
    private final String autor;
    private String prestadoA; // null = disponible

    public Libro(String isbn, String titulo, String autor) {
        if (esVacio(isbn) || esVacio(titulo) || esVacio(autor)) {
            throw new IllegalArgumentException("ISBN, título y autor son obligatorios");
        }
        this.isbn = isbn.trim();
        this.titulo = titulo.trim();
        this.autor = autor.trim();
    }

    private static boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean estaDisponible() {
        return prestadoA == null;
    }

    public void prestar(String persona) {
        if (esVacio(persona)) {
            throw new IllegalArgumentException("Falta el nombre de la persona");
        }
        if (!estaDisponible()) {
            throw new IllegalStateException("El libro ya está prestado");
        }
        prestadoA = persona.trim();
    }

    public void devolver() {
        if (estaDisponible()) {
            throw new IllegalStateException("El libro no estaba prestado");
        }
        prestadoA = null;
    }

    @Override
    public String toString() {
        String estado = estaDisponible() ? "disponible" : "prestado a " + prestadoA;
        return isbn + " | " + titulo + " | " + autor + " | " + estado;
    }
}
