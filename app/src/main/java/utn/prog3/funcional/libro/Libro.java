
package utn.prog3.funcional.libro;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Libro {
    private String titulo;
    private String autor;
    private int paginas;
    private double precio;
}
