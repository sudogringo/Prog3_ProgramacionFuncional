
package utn.prog3.funcional;

import utn.prog3.funcional.alumno.AlumnoStreams;
import utn.prog3.funcional.empleado.EmpleadoStreams;
import utn.prog3.funcional.libro.LibroStreams;
import utn.prog3.funcional.producto.ProductoStreams;

public class Main {
    public static void main(String[] args) {
        System.out.println("Caso Práctico 1: Alumnos");
        AlumnoStreams.run();

        System.out.println("\nCaso Práctico 2: Productos");
        ProductoStreams.run();

        System.out.println("\nCaso Práctico 3: Libros");
        LibroStreams.run();

        System.out.println("\nCaso Práctico 4: Empleados");
        EmpleadoStreams.run();
    }
}

