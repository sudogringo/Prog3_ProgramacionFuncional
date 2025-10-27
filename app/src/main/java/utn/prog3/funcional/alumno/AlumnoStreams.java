
package utn.prog3.funcional.alumno;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AlumnoStreams {
    public static void run() {
        List<Alumno> alumnos = Arrays.asList(
                new Alumno("Juan", 8.5, "Java"),
                new Alumno("Maria", 6.5, "Python"),
                new Alumno("Pedro", 9.0, "Java"),
                new Alumno("Ana", 7.0, "JavaScript"),
                new Alumno("Luis", 5.0, "Python"),
                new Alumno("Laura", 9.5, "Java"),
                new Alumno("Carlos", 6.0, "JavaScript"),
                new Alumno("Sofia", 8.0, "Python")
        );

        // 1. Obtener los nombres de los alumnos aprobados (nota >= 7) en mayúsculas y ordenados.
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("1. Alumnos aprobados: " + aprobados);

        // 2. Calcular el promedio general de notas.
        double promedio = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        System.out.println("2. Promedio general de notas: " + promedio);

        // 3. Agrupar alumnos por curso usando Collectors.groupingBy().
        Map<String, List<Alumno>> porCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("3. Alumnos por curso: " + porCurso);

        // 4. Obtener los 3 mejores promedios.
        List<Double> mejoresPromedios = alumnos.stream()
                .map(Alumno::getNota)
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("4. Los 3 mejores promedios: " + mejoresPromedios);
    }
}
