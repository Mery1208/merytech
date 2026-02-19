package com.mery.models;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Representa un ítem del carrito (producto + cantidad).
 * Usado tanto para el carrito en cookie (anónimo) como para mostrar el carrito
 * de BD.
 */
public class ItemCarrito implements Serializable {

    private Producto producto;
    private int cantidad;

    public ItemCarrito() {
    }

    public ItemCarrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /** Calcula el subtotal (precio × cantidad). */
    public BigDecimal getSubtotal() {
        if (producto == null || producto.getPrecio() == null)
            return BigDecimal.ZERO;
        return producto.getPrecio().multiply(new BigDecimal(cantidad));
    }
}
