package sv.edu.ufg.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sv.edu.ufg.demo.exceptions.ProductoNotFoundException;
import sv.edu.ufg.demo.model.Producto;
import sv.edu.ufg.demo.repository.ProductoRepository;

import java.util.List;
import java.util.Optional;

// Indica que esta clase es un servicio de Spring, que puede ser inyectado en otros componentes.
@Service
public class ProductoServiceImpl implements ProductoService {

    // Inyección de dependencia de ProductoRepository para interactuar con la base de datos.
    @Autowired
    private ProductoRepository productoRepository;

    // Implementación del método para obtener todos los productos.
    @Override
    public List<Producto> getAllProductos() {
        // Utiliza el repositorio para recuperar todos los productos de la base de datos.
        return productoRepository.findAll();
    }

    // Implementación del método para obtener un producto por su ID.
    @Override
    public Producto getProductoById(Integer id) {
        // Utiliza el repositorio para encontrar un producto por su ID.
        Optional<Producto> productoOptional = productoRepository.findById(id);
        // Si el producto no se encuentra, lanza una excepción personalizada.
        return productoOptional.orElseThrow(() -> new ProductoNotFoundException("No existe el Producto con ID: " + id));
    }

    // Implementación del método para guardar o actualizar un producto.
    @Override
    public Producto saveProducto(Producto producto) {
        // Utiliza el repositorio para guardar el producto en la base de datos.
        return productoRepository.save(producto);
    }

    // Implementación del método para eliminar un producto por su ID.
    @Override
    public void deleteProducto(Integer id) {
        if (!productoRepository.existsById(id)) {
            throw new ProductoNotFoundException("No existe el Producto con ID: " + id);
        }
        // Utiliza el repositorio para eliminar el producto por su ID.
        productoRepository.deleteById(id);
    }
}

