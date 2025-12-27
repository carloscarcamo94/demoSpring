package sv.edu.ufg.demo.service;

import sv.edu.ufg.demo.model.Producto;

import java.util.List;

// Interfaz que define un contrato para un servicio relacionado con la gestión de productos.
// Declaración de la interfaz ProductoService, que define el contrato para el servicio de productos.
public interface ProductoService {

    /**
     * Obtiene una lista de todos los productos.
     *
     * @return una lista de objetos Producto.
     */
    List<Producto> getAllProductos();

    /**
     * Obtiene un producto por su ID.
     *
     * @param id el identificador del producto a obtener.
     * @return el objeto Producto correspondiente al ID proporcionado.
     */
    Producto getProductoById(Integer id);

    /**
     * Guarda un nuevo producto o actualiza uno existente.
     *
     * @param producto el objeto Producto a guardar o actualizar.
     * @return el objeto Producto guardado o actualizado.
     */
    Producto saveProducto(Producto producto);

    /**
     * Elimina un producto por su ID.
     *
     * @param id el identificador del producto a eliminar.
     */
    void deleteProducto(Integer id);
}


