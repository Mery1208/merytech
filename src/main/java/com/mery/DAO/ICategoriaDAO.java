package com.mery.DAO;

import com.mery.models.Categoria;
import java.util.List;

/**
 * Interfaz DAO para operaciones sobre la tabla 'categorias'.
 */
public interface ICategoriaDAO {

    /** Devuelve todas las categorías ordenadas por nombre. */
    List<Categoria> getAll();

    /** Busca una categoría por su ID. */
    Categoria getById(int idCategoria);
}
