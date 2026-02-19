package com.mery.DAO;

/**
 * Patrón Factory para la creación de DAOs.
 * Centraliza la instanciación de todos los objetos DAO.
 */
public class DAOFactory {

    /** Devuelve una instancia del DAO de usuarios. */
    public static IUsuarioDAO getUsuarioDAO() {
        return new UsuarioDAO();
    }

    /** Devuelve una instancia del DAO de categorías. */
    public static ICategoriaDAO getCategoriaDAO() {
        return new CategoriaDAO();
    }

    /** Devuelve una instancia del DAO de productos. */
    public static IProductoDAO getProductoDAO() {
        return new ProductoDAO();
    }

    /** Devuelve una instancia del DAO de pedidos. */
    public static IPedidoDAO getPedidoDAO() {
        return new PedidoDAO();
    }
}
