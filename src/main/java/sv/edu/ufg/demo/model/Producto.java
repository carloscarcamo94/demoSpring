package sv.edu.ufg.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

// Genera automáticamente getters para todos los campos.
@Getter
// Genera automáticamente setters para todos los campos.
@Setter
// Genera un constructor con un argumento para cada campo.
@AllArgsConstructor
// Genera un constructor sin argumentos.
@NoArgsConstructor
// Proporciona un patrón de diseño de "Builder" para la clase.
@Builder
// Genera automáticamente un método toString() que incluye todos los campos.
@ToString

// Indica que esta clase es una entidad JPA y se mapea a una tabla llamada "producto".
@Entity(name="producto")
public class Producto {
    // Especifica el campo id como la clave primaria de la entidad.
    @Id
    // Indica que el valor del campo id se generará automáticamente.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Campo para almacenar el nombre del producto.
    private String nombre;

    // Campo para almacenar el precio del producto.
    private Double precio;

    // Campo para almacenar la cantidad del producto.
    private Integer cantidad;

    // Campo para almacenar el código del fabricante del producto.
    private Integer codigo_fabricante;
}

