package sv.edu.ufg.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductoRequestDTO {
    @NotBlank(message = "Invalid Name: Empty name")
    @NotNull(message = "Invalid Name: Name is NULL")
    private String nombre;
    @NotNull(message = "Invalid Price: Price is NULL")
    private Double precio;
    @NotNull(message = "Invalid Quantity: Quantity is NULL")
    private Integer cantidad;
    @NotNull(message = "Invalid Manufacture Code: Manufacture Code is NULL")
    private Integer codigo_fabricante;
}
