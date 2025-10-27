
package utn.prog3.funcional.libro;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LibroStreams {
    public static void run() {
        List<Libro> libros = Arrays.asList(
                new Libro("El señor de los anillos", "J.R.R. Tolkien", 1200, 25.0),
                new Libro("Cien años de soledad", "Gabriel García Márquez", 400, 20.0),
                new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 800, 30.0),
                new Libro("Un mundo feliz", "Aldous Huxley", 350, 15.0),
                new Libro("1984", "George Orwell", 300, 12.0),
                new Libro("El principito", "Antoine de Saint-Exupéry", 100, 10.0)
        );

        // 1. Listar los títulos de los libros con más de 300 páginas, ordenados alfabéticamente.
        List<String> titulos = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("1. Libros con más de 300 páginas: " + titulos);

        // 2. Calcular el promedio de páginas de todos los libros.
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0.0);
        System.out.println("2. Promedio de páginas: " + promedioPaginas);

        // 3. Agrupar los libros por autor y contar cuántos libros tiene cada uno.
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(Libro::getAutor, Collectors.counting()));
        System.out.println("3. Libros por autor: " + librosPorAutor);

        // 4. Obtener el libro más caro de la lista.
        Libro masCaro = libros.stream()
                .max(Comparator.comparing(Libro::getPrecio))
                .orElse(null);
        System.out.println("4. Libro más caro: " + masCaro);
    }
}
