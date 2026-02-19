package com.mery.DAO;

import com.mery.models.LineaPedido;
import com.mery.models.Pedido;
import java.util.List;

/**
 * Interfaz DAO para operaciones sobre pedidos y líneas de pedido.
 */
public interface IPedidoDAO {

    /** Obtiene el carrito activo (estado='c') del usuario, o null si no existe. */
    Pedido getCarrito(int idUsuario);

    /** Crea un nuevo carrito para el usuario y devuelve su ID. */
    int crearCarrito(int idUsuario);

    /** Añade un producto al carrito o incrementa la cantidad si ya existe. */
    void addOActualizarLinea(int idPedido, int idProducto, int cantidad);

    /** Actualiza la cantidad de una línea existente. */
    void actualizarCantidad(int idLinea, int cantidad);

    /** Elimina una línea del carrito. */
    void eliminarLinea(int idLinea);

    /** Elimina todas las líneas del carrito. */
    void vaciarCarrito(int idPedido);

    /** Elimina el pedido completo (líneas + cabecera). */
    void eliminarPedido(int idPedido);

    /** Marca el pedido como finalizado y calcula importe + IVA. */
    void finalizarPedido(int idPedido);

    /** Devuelve todos los pedidos finalizados de un usuario. */
    List<Pedido> getPedidosFinalizados(int idUsuario);

    /** Devuelve las líneas de un pedido con datos del producto. */
    List<LineaPedido> getLineasConProducto(int idPedido);
}
