package com.mery.controllers;

import com.mery.DAO.DAOFactory;
import com.mery.DAO.IProductoDAO;
import com.mery.models.Producto;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controlador de detalle de producto.
 */
@WebServlet(name = "ProductoDetalleController", urlPatterns = { "/Producto" })
public class ProductoDetalleController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/Home");
            return;
        }
        try {
            int id = Integer.parseInt(idParam);
            IProductoDAO productoDAO = DAOFactory.getProductoDAO();
            Producto producto = productoDAO.getById(id);
            if (producto == null) {
                response.sendError(404);
                return;
            }
            request.setAttribute("producto", producto);
            request.getRequestDispatcher("/WEB-INF/vistas/detalle.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/Home");
        }
    }
}
