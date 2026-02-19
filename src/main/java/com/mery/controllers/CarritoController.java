package com.mery.controllers;

import com.mery.DAO.DAOFactory;
import com.mery.DAO.IPedidoDAO;
import com.mery.models.ItemCarrito;
import com.mery.models.LineaPedido;
import com.mery.models.Pedido;
import com.mery.models.Producto;
import com.mery.models.Usuario;
import com.mery.utils.CarritoUtils;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Controlador del carrito de la compra.
 * - Usuario registrado: carrito en BD (tabla pedidos estado='c')
 * - Usuario anónimo: carrito en cookie JSON (2 días)
 */
@WebServlet(name = "CarritoController", urlPatterns = { "/Carrito" })
public class CarritoController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuarioLogado") : null;

        List<ItemCarrito> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        if (usuario != null) {
            // Usuario registrado: carrito en BD
            IPedidoDAO pedidoDAO = DAOFactory.getPedidoDAO();
            Pedido carrito = pedidoDAO.getCarrito(usuario.getIdUsuario());
            if (carrito != null) {
                for (LineaPedido lp : carrito.getLineas()) {
                    ItemCarrito item = new ItemCarrito(lp.getProducto(), lp.getCantidad());
                    items.add(item);
                    total = total.add(item.getSubtotal());
                }
                request.setAttribute("idPedido", carrito.getIdPedido());
                request.setAttribute("lineas", carrito.getLineas());
            }
        } else {
            // Usuario anónimo: carrito en cookie
            items = CarritoUtils.leerCarritoCookie(request);
            for (ItemCarrito item : items) {
                total = total.add(item.getSubtotal());
            }
        }

        BigDecimal iva = total.multiply(new BigDecimal("0.21")).setScale(2, java.math.RoundingMode.HALF_UP);
        request.setAttribute("items", items);
        request.setAttribute("total", total);
        request.setAttribute("iva", iva);
        request.setAttribute("totalConIva", total.add(iva));
        request.getRequestDispatcher("/WEB-INF/vistas/carrito.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        HttpSession session = request.getSession(false);
        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuarioLogado") : null;

        if ("añadir".equals(accion)) {
            int idProducto = Integer.parseInt(request.getParameter("idProducto"));
            int cantidad = Integer
                    .parseInt(request.getParameter("cantidad") != null ? request.getParameter("cantidad") : "1");

            if (usuario != null) {
                IPedidoDAO pedidoDAO = DAOFactory.getPedidoDAO();
                Pedido carrito = pedidoDAO.getCarrito(usuario.getIdUsuario());
                int idPedido = (carrito != null) ? carrito.getIdPedido()
                        : pedidoDAO.crearCarrito(usuario.getIdUsuario());
                pedidoDAO.addOActualizarLinea(idPedido, idProducto, cantidad);
            } else {
                // Carrito en cookie
                Producto prod = DAOFactory.getProductoDAO().getById(idProducto);
                List<ItemCarrito> items = CarritoUtils.leerCarritoCookie(request);
                boolean encontrado = false;
                for (ItemCarrito item : items) {
                    if (item.getProducto().getIdProducto() == idProducto) {
                        item.setCantidad(item.getCantidad() + cantidad);
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado)
                    items.add(new ItemCarrito(prod, cantidad));
                CarritoUtils.guardarCarritoCookie(response, items);
            }
            response.sendRedirect(request.getContextPath() + "/Carrito");

        } else if ("eliminar".equals(accion)) {
            if (usuario != null) {
                int idLinea = Integer.parseInt(request.getParameter("idLinea"));
                DAOFactory.getPedidoDAO().eliminarLinea(idLinea);
            } else {
                int idProducto = Integer.parseInt(request.getParameter("idProducto"));
                List<ItemCarrito> items = CarritoUtils.leerCarritoCookie(request);
                items.removeIf(i -> i.getProducto().getIdProducto() == idProducto);
                CarritoUtils.guardarCarritoCookie(response, items);
            }
            response.sendRedirect(request.getContextPath() + "/Carrito");

        } else if ("vaciar".equals(accion)) {
            if (usuario != null) {
                int idPedido = Integer.parseInt(request.getParameter("idPedido"));
                DAOFactory.getPedidoDAO().vaciarCarrito(idPedido);
            } else {
                CarritoUtils.borrarCarritoCookie(response);
            }
            response.sendRedirect(request.getContextPath() + "/Carrito");

        } else if ("finalizar".equals(accion)) {
            if (usuario != null) {
                int idPedido = Integer.parseInt(request.getParameter("idPedido"));
                DAOFactory.getPedidoDAO().finalizarPedido(idPedido);
                response.sendRedirect(request.getContextPath() + "/MisPedidos");
            } else {
                response.sendRedirect(request.getContextPath() + "/Login");
            }
        }
    }
}
