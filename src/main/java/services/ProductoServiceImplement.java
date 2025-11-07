package services;

import models.Producto;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImplement implements ProductoService {

    @Override
    public List<Producto> listar() {
        return Arrays.asList(
                new Producto(1L, "Laptop", "Computación", 250.25),
                new Producto(2L, "Refrigeradora", "Cocina", 745.31),
                new Producto(3L, "Cama", "Dormitorio", 350.21)
        );
    }

    @Override
    public Optional<Producto> porId(Long id) {
        return listar().stream()
                .filter(p -> p.getIdProducto().equals(id))  // CORREGIDO: usar equals para objetos Long
                .findFirst();
    }

    @Override
    public void guardar(Producto producto) {
        // Implementación básica para guardar producto
        // En una implementación real, aquí guardarías en una base de datos o lista
        System.out.println("Guardando producto: " + producto.getNombre());
        // Lógica de guardado...
    }

    @Override
    public void eliminar(Long id) {
        // Implementación básica para eliminar producto
        // En una implementación real, aquí eliminarías de una base de datos o lista
        System.out.println("Eliminando producto con ID: " + id);
        // Lógica de eliminación...
    }
}