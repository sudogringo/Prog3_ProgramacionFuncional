
package utn.prog3.funcional.producto;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductoStreams {
    public static void run() {
        List<Producto> productos = Arrays.asList(
                new Producto("Laptop", "Electrónica", 1200.0, 10),
                new Producto("Mouse", "Electrónica", 25.0, 50),
                new Producto("Teclado", "Electrónica", 75.0, 30),
                new Producto("Monitor", "Electrónica", 300.0, 20),
                new Producto("Silla", "Hogar", 150.0, 15),
                new Producto("Mesa", "Hogar", 250.0, 5),
                new Producto("Lámpara", "Hogar", 50.0, 40)
        );

        // 1. Listar los productos con precio mayor a 100, ordenados por precio descendente.
        List<Producto> caros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted((p1, p2) -> Double.compare(p2.getPrecio(), p1.getPrecio()))
                .collect(Collectors.toList());
        System.out.println("1. Productos con precio mayor a 100: " + caros);

        // 2. Agrupar productos por categoría y calcular el stock total.
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)));
        System.out.println("2. Stock por categoría: " + stockPorCategoria);

        // 3. Generar un String separando con ";" cada producto que contenga nombre y precio.
        String productosString = productos.stream()
                .map(p -> p.getNombre() + ";" + p.getPrecio())
                .collect(Collectors.joining("; "));
        System.out.println("3. Productos (nombre;precio): " + productosString);

        // 4. Calcular el precio promedio general y por categoría.
        double promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);
        System.out.println("4. Precio promedio general: " + promedioGeneral);

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)));
        System.out.println("4. Precio promedio por categoría: " + promedioPorCategoria);
    }
}
