package sv.edu.ufg.demo.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.edu.ufg.demo.dto.ProductoRequestDTO;
import sv.edu.ufg.demo.model.Producto;
import sv.edu.ufg.demo.service.ProductoServiceImpl;

import java.util.List;

// Indica que esta clase es un controlador REST que maneja solicitudes HTTP.
@RestController
// Define la ruta base para todas las solicitudes manejadas por este controlador.
@RequestMapping("/api/productos")
// Permite solicitudes de orígenes cruzados (CORS) desde cualquier dominio.
@CrossOrigin
public class ProductoController {

    // Inyección de dependencia del servicio de productos.
    @Autowired
    private ProductoServiceImpl productoService;

    // Maneja las solicitudes GET a la ruta base (/api/productos) y devuelve una lista de productos.
    @GetMapping
    public ResponseEntity<List<Producto>> getAllProductos() {
        // Llama al servicio para obtener todos los productos y los envuelve en una respuesta HTTP con estado OK.
        return ResponseEntity.ok().body(productoService.getAllProductos());
    }

    // Maneja las solicitudes GET a /api/productos/{id} y devuelve un producto específico por ID.
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Integer id) {
        // Llama al servicio para obtener el producto por ID y lo envuelve en una respuesta HTTP con estado OK.
        return ResponseEntity.ok().body(productoService.getProductoById(id));
    }

    // Maneja las solicitudes POST a /api/productos para crear un nuevo producto.
    @PostMapping
    public ResponseEntity<Producto> createProducto(@Valid @RequestBody ProductoRequestDTO productoDTO) {
        // Construye un objeto Producto a partir del DTO recibido.
        Producto producto = Producto.builder()
                .nombre(productoDTO.getNombre())
                .precio(productoDTO.getPrecio())
                .cantidad(productoDTO.getCantidad())
                .codigo_fabricante(productoDTO.getCodigo_fabricante())
                .build();
        // Llama al servicio para guardar el producto y lo envuelve en una respuesta HTTP con estado CREATED.
        return new ResponseEntity<>(productoService.saveProducto(producto), HttpStatus.CREATED);
    }

    // Maneja las solicitudes PUT a /api/productos/{id} para actualizar un producto existente.
    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable Integer id, @RequestBody ProductoRequestDTO productoDTO) {
        // Llama al servicio para obtener el producto existente por ID.
        Producto producto = productoService.getProductoById(id);
        // Actualiza los campos del producto con los datos del DTO recibido.
        producto.setId(id);
        producto.setNombre(productoDTO.getNombre());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setCantidad(productoDTO.getCantidad());
        producto.setCodigo_fabricante(productoDTO.getCodigo_fabricante());
        // Llama al servicio para guardar el producto actualizado
        Producto updatedProducto = productoService.saveProducto(producto);
        return ResponseEntity.ok(updatedProducto);
    }

    // Maneja las solicitudes DELETE a /api/productos/{id} para eliminar un producto.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Integer id) {
        // Llama al servicio para eliminar el producto por ID.
        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
}
