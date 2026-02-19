package com.mery.models;

import java.io.Serializable;

/**
 * Modelo que representa una línea de pedido (tabla lineaspedidos).
 * Incluye referencia al Producto para mostrar datos en las vistas.
 */
public class LineaPedido implements Serializable {

    private int idLinea;
    private int idPedido;
    private int idProducto;
    private int cantidad;
    private Producto producto; // JOIN con productos

    public LineaPedido() {
    }

    public int getIdLinea() {
        return idLinea;
    }

    public void setIdLinea(int idLinea) {
        this.idLinea = idLinea;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}
