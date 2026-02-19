package com.mery.controllers;

import com.mery.DAO.DAOFactory;
import com.mery.DAO.IPedidoDAO;
import com.mery.DAO.IUsuarioDAO;
import com.mery.models.ItemCarrito;
import com.mery.models.Pedido;
import com.mery.models.Usuario;
import com.mery.utils.CarritoUtils;
import com.mery.utils.PasswordUtils;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Controlador de login. Valida email + password (MD5).
 * Al hacer login, fusiona el carrito anónimo (cookie) con el carrito de BD.
 */
@WebServlet(name = "LoginController", urlPatterns = { "/Login" })
public class LoginController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        IUsuarioDAO usuarioDAO = DAOFactory.getUsuarioDAO();
        Usuario usuario = usuarioDAO.getUsuarioByEmail(email);

        if (usuario == null || !usuario.getPassword().equals(PasswordUtils.getMD5(password))) {
            request.setAttribute("error", "Email o contraseña incorrectos");
            request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
            return;
        }

        // Actualizar último acceso
        usuarioDAO.actualizarUltimoAcceso(usuario.getIdUsuario());

        // Crear sesión
        HttpSession session = request.getSession();
        session.setAttribute("usuarioLogado", usuario);

        // Fusionar carrito anónimo (cookie) con carrito de BD
        List<ItemCarrito> carritoAnonimo = CarritoUtils.leerCarritoCookie(request);
        if (carritoAnonimo != null && !carritoAnonimo.isEmpty()) {
            IPedidoDAO pedidoDAO = DAOFactory.getPedidoDAO();
            Pedido carritoBD = pedidoDAO.getCarrito(usuario.getIdUsuario());
            int idPedido;
            if (carritoBD == null) {
                idPedido = pedidoDAO.crearCarrito(usuario.getIdUsuario());
            } else {
                idPedido = carritoBD.getIdPedido();
            }
            for (ItemCarrito item : carritoAnonimo) {
                pedidoDAO.addOActualizarLinea(idPedido, item.getProducto().getIdProducto(), item.getCantidad());
            }
            // Borrar la cookie
            CarritoUtils.borrarCarritoCookie(response);
        }

        response.sendRedirect(request.getContextPath() + "/Home");
    }
}
