# Biblioteca (Java, consola)

Gestión de libros y préstamos: listar, buscar, añadir, prestar y devolver.
Proyecto de práctica desarrollado con ayuda de IA (Claude).

- `Libro`: datos y estado de un libro, con validaciones.
- `Biblioteca`: reglas, usando un `Map` indexado por ISBN.
- `Main`: menú de consola y control de errores.
- `test/BibliotecaTest`: pruebas sin dependencias externas.

Los datos se guardan en memoria: se pierden al cerrar el programa.

## Ejecutar (Java 11 o superior), desde esta carpeta

```bash
javac -encoding UTF-8 -d out src/biblioteca/*.java test/BibliotecaTest.java
java -cp out biblioteca.Main
java -cp out BibliotecaTest
```
