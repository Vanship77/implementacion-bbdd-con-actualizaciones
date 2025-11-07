package services;
//  Indica que esta interfaz pertenece al paquete 'services'.
// Esto ayuda a mantener el código organizado por capas (MVC, por ejemplo).

/**
 * AUTOR : GABRIEL QUIJIJE PAZMIÑO
 * FECHA : 19/11/25
 * DESCRIPCIÓN : Esta interfaz define el contrato para el manejo de productos
 * dentro del sistema. Es parte de la capa de servicio (Service Layer) y declara
 * las operaciones que se pueden realizar sobre los productos, como listarlos.
 */

import java.util.List;  //  Importa la clase List del paquete java.util
import java.util.Optional;

import models.Producto; //  Importa la clase Producto del paquete 'models'

/**
 * La interfaz ProductoService sirve como "contrato" que define qué operaciones
 * deben implementarse para manejar productos en la aplicación.
 */
public interface ProductoService {

    /**
     * Método que debe devolver una lista con todos los productos disponibles.
     *
     * @return una lista de objetos de tipo Producto
     */
    List<Producto> listar();

    Optional<Producto> porId(Long id);

    void guardar(Producto producto);

    void eliminar(Long id);
}
