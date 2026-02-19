package com.mery.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo que representa un pedido (tabla pedidos).
 * Estado: 'c' = carrito en curso, 'f' = finalizado.
 */
public class Pedido implements Serializable {

    private int idPedido;
    private Date fecha;
    private char estado; // 'c' o 'f'
    private int idUsuario;
    private BigDecimal importe;
    private BigDecimal iva;
    private List<LineaPedido> lineas = new ArrayList<>();

    public Pedido() {
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public char getEstado() {
        return estado;
    }

    public void setEstado(char estado) {
        this.estado = estado;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public BigDecimal getIva() {
        return iva;
    }

    public void setIva(BigDecimal iva) {
        this.iva = iva;
    }

    public List<LineaPedido> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaPedido> lineas) {
        this.lineas = lineas;
    }

    /** Total con IVA incluido. */
    public BigDecimal getTotalConIva() {
        if (importe == null || iva == null)
            return BigDecimal.ZERO;
        return importe.add(iva);
    }
}
