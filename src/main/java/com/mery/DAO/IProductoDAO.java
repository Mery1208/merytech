package com.mery.DAO;

import com.mery.models.Producto;
import java.util.List;
import java.util.Map;

/**
 * Interfaz DAO para operaciones sobre la tabla 'productos'.
 */
public interface IProductoDAO {

    /** Devuelve todos los productos. */
    List<Producto> getAll();

    /** Busca un producto por su ID. */
    Producto getById(int idProducto);

    /**
     * Busca productos aplicando filtros dinámicos.
     * Claves del mapa: "nombre", "marca", "idCategoria", "precioMin", "precioMax"
     */
    List<Producto> buscar(Map<String, String> filtros);
}
