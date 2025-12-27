package sv.edu.ufg.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sv.edu.ufg.demo.model.Producto;

// La interfaz ProductoRepository extiende JpaRepository, que es una interfaz proporcionada por Spring Data JPA.
// JpaRepository proporciona métodos CRUD (Crear, Leer, Actualizar, Borrar) para interactuar con la base de datos.
// Se especifica el tipo de entidad (Producto) y el tipo de la clave primaria (Integer) como parámetros genéricos.
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}

