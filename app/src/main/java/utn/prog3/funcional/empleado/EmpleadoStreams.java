
package utn.prog3.funcional.empleado;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmpleadoStreams {
    public static void run() {
        List<Empleado> empleados = Arrays.asList(
                new Empleado("Juan", "Ventas", 2500.0, 30),
                new Empleado("Maria", "Marketing", 3000.0, 25),
                new Empleado("Pedro", "Ventas", 1800.0, 35),
                new Empleado("Ana", "Recursos Humanos", 3500.0, 28),
                new Empleado("Luis", "Marketing", 2800.0, 40),
                new Empleado("Laura", "Ventas", 2200.0, 22),
                new Empleado("Carlos", "Recursos Humanos", 4000.0, 45)
        );

        // 1. Obtener la lista de empleados cuyo salario sea mayor a 2000, ordenados por salario descendente.
        List<Empleado> ricos = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparing(Empleado::getSalario).reversed())
                .collect(Collectors.toList());
        System.out.println("1. Empleados con salario mayor a 2000: " + ricos);

        // 2. Calcular el salario promedio general.
        double promedioSalario = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);
        System.out.println("2. Salario promedio general: " + promedioSalario);

        // 3. Agrupar los empleados por departamento y calcular la suma de salarios de cada uno.
        Map<String, Double> salariosPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)));
        System.out.println("3. Salarios por departamento: " + salariosPorDepto);

        // 4. Obtener los nombres de los 2 empleados más jóvenes.
        List<String> jovenes = empleados.stream()
                .sorted(Comparator.comparing(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .collect(Collectors.toList());
        System.out.println("4. Los 2 empleados más jóvenes: " + jovenes);
    }
}
