package com.mery.controllers;

import com.mery.DAO.DAOFactory;
import com.mery.DAO.IPedidoDAO;
import com.mery.DAO.IUsuarioDAO;
import com.mery.models.ItemCarrito;
import com.mery.models.Pedido;
import com.mery.models.Usuario;
import com.mery.utils.CarritoUtils;
import com.mery.utils.PasswordUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

/**
 * Controlador de registro de nuevos usuarios.
 * El avatar se guarda en user.home/merytech_uploads/avatares/ con nombre UUID,
 * compatible con el MediaServlet para servirlo.
 */
@WebServlet(name = "RegistroController", urlPatterns = { "/Registro" })
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 1024 * 1024 * 5, maxRequestSize = 1024 * 1024 * 10)
public class RegistroController extends HttpServlet {

    private static final String RUTA_AVATARES = System.getProperty("user.home") + File.separator + "merytech_uploads"
            + File.separator + "avatares";

    private static final Set<String> TIPOS_IMAGEN = Set.of("image/jpeg", "image/png", "image/webp");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/vistas/registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String password = request.getParameter("password");
        String repitePassword = request.getParameter("repitePassword");

        if (!password.equals(repitePassword)) {
            request.setAttribute("error", "Las contrasenas no coinciden");
            request.getRequestDispatcher("/WEB-INF/vistas/registro.jsp").forward(request, response);
            return;
        }

        IUsuarioDAO dao = DAOFactory.getUsuarioDAO();
        String email = request.getParameter("email");

        if (dao.emailExiste(email)) {
            request.setAttribute("error", "El email ya esta registrado");
            request.getRequestDispatcher("/WEB-INF/vistas/registro.jsp").forward(request, response);
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setPassword(PasswordUtils.getMD5(password));
        usuario.setNombre(request.getParameter("nombre"));
        usuario.setApellidos(request.getParameter("apellidos"));
        usuario.setNif(request.getParameter("nif"));
        usuario.setTelefono(request.getParameter("telefono"));
        usuario.setDireccion(request.getParameter("direccion"));
        usuario.setCodigoPostal(request.getParameter("codigoPostal"));
        usuario.setLocalidad(request.getParameter("localidad"));
        usuario.setProvincia(request.getParameter("provincia"));

        // Gestionar avatar con UUID — guardado fuera del WAR
        Part avatarPart = request.getPart("avatar");
        if (avatarPart != null && avatarPart.getSize() > 0
                && TIPOS_IMAGEN.contains(avatarPart.getContentType())) {

            String extension = obtenerExtension(avatarPart.getContentType());
            String nombreFichero = UUID.randomUUID().toString() + extension;

            File dirAvatares = new File(RUTA_AVATARES);
            if (!dirAvatares.exists())
                dirAvatares.mkdirs();

            try (InputStream is = avatarPart.getInputStream()) {
                Files.copy(is, new File(dirAvatares, nombreFichero).toPath(),
                        StandardCopyOption.REPLACE_EXISTING);
            }
            usuario.setAvatarRuta(nombreFichero);
        } else {
            usuario.setAvatarRuta("default.jpg");
        }

        dao.registrarUsuario(usuario);

        // Auto-login logic
        Usuario usuarioRegistrado = dao.getUsuarioByEmail(email);

        if (usuarioRegistrado != null) {
            dao.actualizarUltimoAcceso(usuarioRegistrado.getIdUsuario());

            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioRegistrado);

            // Merge anonymous cart
            List<ItemCarrito> carritoAnonimo = CarritoUtils.leerCarritoCookie(request);
            if (carritoAnonimo != null && !carritoAnonimo.isEmpty()) {
                IPedidoDAO pedidoDAO = DAOFactory.getPedidoDAO();
                Pedido carritoBD = pedidoDAO.getCarrito(usuarioRegistrado.getIdUsuario());
                int idPedido;
                if (carritoBD == null) {
                    idPedido = pedidoDAO.crearCarrito(usuarioRegistrado.getIdUsuario());
                } else {
                    idPedido = carritoBD.getIdPedido();
                }
                for (ItemCarrito item : carritoAnonimo) {
                    pedidoDAO.addOActualizarLinea(idPedido, item.getProducto().getIdProducto(), item.getCantidad());
                }
                CarritoUtils.borrarCarritoCookie(response);
            }

            response.sendRedirect(request.getContextPath() + "/Home");
        } else {
            response.sendRedirect(request.getContextPath() + "/Login?registrado=ok");
        }
    }

    private String obtenerExtension(String mime) {
        switch (mime) {
            case "image/png":
                return ".png";
            case "image/webp":
                return ".webp";
            default:
                return ".jpg";
        }
    }
}
