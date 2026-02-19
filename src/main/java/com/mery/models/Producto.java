package com.mery.models;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Modelo (POJO) que representa un producto de la tienda.
 * Corresponde a la tabla 'productos' de la base de datos.
 */
public class Producto implements Serializable {

    private int idProducto;
    private int idCategoria;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private String marca;
    private String imagen;

    private String nombreCategoria;

    public Producto() {
    }

    // Getters y Setters
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombreCategory() {
        return nombreCategoria;
    }

    public void setNombreCategory(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public String getCategoriaPath() {
        if (nombreCategoria == null)
            return "otros";
        String s = nombreCategoria.toLowerCase().trim();
        s = s.replace(" ", "");
        s = s.replace("á", "a").replace("é", "e").replace("í", "i").replace("ó", "o").replace("ú", "u");
        s = s.replace("ñ", "n");
        return s;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    @Override
    public String toString() {
        return "Producto{id=" + idProducto + ", nombre='" + nombre + "', precio=" + precio + ", categoria='"
                + nombreCategoria + "'}";
    }
}
