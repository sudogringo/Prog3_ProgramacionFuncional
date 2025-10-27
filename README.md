
# Actividad Funcional

Este proyecto es una aplicación Java que demuestra el uso de Streams de Java para resolver cuatro casos prácticos diferentes.

## Cómo Ejecutar

Para ejecutar la aplicación, use el siguiente comando de Gradle desde la raíz del proyecto:

```bash
./gradlew run
```

## Casos

### 1. Alumno

Este caso realiza las siguientes operaciones sobre una lista de alumnos:
*   Obtiene los nombres de los alumnos aprobados (nota >= 7) en mayúsculas y ordenados.
*   Calcula el promedio general de notas.
*   Agrupa los alumnos por curso.
*   Obtiene los 3 mejores promedios.

### 2. Producto

Este caso realiza las siguientes operaciones sobre una lista de productos:
*   Lista los productos con un precio mayor a 100, ordenados por precio descendente.
*   Agrupa los productos por categoría y calcula el stock total de cada una.
*   Genera un string con "nombre;precio" por cada producto.
*   Calcula el precio promedio general y el precio promedio por categoría.

### 3. Libro

Este caso realiza las siguientes operaciones sobre una lista de libros:
*   Lista los títulos de los libros con más de 300 páginas, ordenados alfabéticamente.
*   Calcula el promedio de páginas de todos los libros.
*   Agrupa los libros por autor y cuenta cuántos libros tiene cada uno.
*   Obtiene el libro más caro.

### 4. Empleado

Este caso realiza las siguientes operaciones sobre una lista de empleados:
*   Lista los empleados con un salario mayor a 2000, ordenados por salario descendente.
*   Calcula el salario promedio general.
*   Agrupa los empleados por departamento y calcula la suma de salarios de cada uno.
*   Obtiene los nombres de los 2 empleados más jóvenes.
