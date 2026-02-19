package com.mery.controllers;

import com.mery.DAO.DAOFactory;
import com.mery.DAO.IPedidoDAO;
import com.mery.models.Pedido;
import com.mery.models.Usuario;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Controlador que muestra el historial de pedidos finalizados del usuario.
 */
@WebServlet(name = "PedidosController", urlPatterns = { "/MisPedidos" })
public class PedidosController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");

        IPedidoDAO pedidoDAO = DAOFactory.getPedidoDAO();
        List<Pedido> pedidos = pedidoDAO.getPedidosFinalizados(usuario.getIdUsuario());

        request.setAttribute("pedidos", pedidos);
        request.getRequestDispatcher("/WEB-INF/vistas/pedidos.jsp").forward(request, response);
    }
}
