package com.mery.models;

import java.io.Serializable;

/**
 * Modelo (POJO) que representa una categoría de productos.
 * Corresponde a la tabla 'categorias' de la base de datos.
 */
public class Categoria implements Serializable {

    private int idCategoria;
    private String nombre;
    private String imagen;

    public Categoria() {
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    @Override
    public String toString() {
        return "Categoria{id=" + idCategoria + ", nombre='" + nombre + "'}";
    }
}
