package com.mery.controllers;

import com.mery.DAO.DAOFactory;
import com.mery.DAO.IProductoDAO;
import com.mery.models.Producto;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controlador principal de la tienda. Carga productos con filtros opcionales.
 * Parámetros de filtro: nombre, marca, idCategoria, precioMin, precioMax.
 */
@WebServlet(name = "HomeController", urlPatterns = { "/Home" })
public class HomeController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Map<String, String> filtros = new HashMap<>(); // declarar aquí para poder reutilizar en el catch
        try {
            IProductoDAO productoDAO = DAOFactory.getProductoDAO();

            // Recoger filtros del request
            String nombre = request.getParameter("nombre");
            String marca = request.getParameter("marca");
            String idCategoria = request.getParameter("idCategoria");
            String precioMin = request.getParameter("precioMin");
            String precioMax = request.getParameter("precioMax");

            if (nombre != null && !nombre.trim().isEmpty())
                filtros.put("nombre", nombre.trim());
            if (marca != null && !marca.trim().isEmpty())
                filtros.put("marca", marca.trim());
            if (idCategoria != null && !idCategoria.trim().isEmpty())
                filtros.put("idCategoria", idCategoria.trim());
            if (precioMin != null && !precioMin.trim().isEmpty())
                filtros.put("precioMin", precioMin.trim());
            if (precioMax != null && !precioMax.trim().isEmpty())
                filtros.put("precioMax", precioMax.trim());

            List<Producto> productos = productoDAO.buscar(filtros.isEmpty() ? null : filtros);
            request.setAttribute("productos", productos);
            request.setAttribute("filtros", filtros);

        } catch (Exception e) {
            // registrar excepción para diagnóstico
            e.printStackTrace(); // Para logs del servidor
            request.setAttribute("error", "Error cargando productos: " + e.getMessage());
            request.setAttribute("productos", new java.util.ArrayList<Producto>());
            // asegurar que filtros existe para evitar errores en el JSP
            request.setAttribute("filtros", filtros);
        }

        request.getRequestDispatcher("/WEB-INF/vistas/home.jsp").forward(request, response);
    }
}
