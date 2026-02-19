package com.mery.controllers;

import com.mery.DAO.DAOFactory;
import com.mery.DAO.IUsuarioDAO;
import com.mery.models.Usuario;
import com.mery.utils.PasswordUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import java.util.Set;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

/**
 * Controlador de edición de perfil de usuario.
 * Los avatares se guardan en user.home/merytech_uploads/avatares/ fuera del WAR
 * siguiendo el mismo patrón que el MediaServlet del profesor.
 */
@WebServlet(name = "PerfilController", urlPatterns = { "/Perfil" })
@MultipartConfig(fileSizeThreshold = 1024 * 1024, // 1MB en RAM
        maxFileSize = 1024 * 1024 * 5, // 5MB máximo archivo
        maxRequestSize = 1024 * 1024 * 10 // 10MB máximo request
)
public class PerfilController extends HttpServlet {

    // Misma ruta que MediaServlet para que pueda servirlos
    private static final String RUTA_AVATARES = System.getProperty("user.home") + File.separator + "merytech_uploads"
            + File.separator + "avatares";

    private static final Set<String> TIPOS_IMAGEN = Set.of("image/jpeg", "image/png", "image/webp");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/vistas/perfil.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);
        Usuario usuarioLogado = (Usuario) session.getAttribute("usuarioLogado");

        IUsuarioDAO usuarioDAO = DAOFactory.getUsuarioDAO();
        String accion = request.getParameter("accion");

        if ("datos".equals(accion)) {
            usuarioLogado.setNombre(request.getParameter("nombre"));
            usuarioLogado.setApellidos(request.getParameter("apellidos"));
            usuarioLogado.setTelefono(request.getParameter("telefono"));
            usuarioLogado.setDireccion(request.getParameter("direccion"));
            usuarioLogado.setCodigoPostal(request.getParameter("codigoPostal"));
            usuarioLogado.setLocalidad(request.getParameter("localidad"));
            usuarioLogado.setProvincia(request.getParameter("provincia"));

            // Gestionar avatar — se guarda fuera del WAR con nombre UUID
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
                usuarioLogado.setAvatarRuta(nombreFichero);
            }

            usuarioDAO.actualizarPerfil(usuarioLogado);
            session.setAttribute("usuarioLogado", usuarioLogado);
            request.setAttribute("exito", "Perfil actualizado correctamente");

        } else if ("password".equals(accion)) {
            String passActual = request.getParameter("passActual");
            String passNueva = request.getParameter("passNueva");
            String passNueva2 = request.getParameter("passNueva2");

            if (!usuarioLogado.getPassword().equals(PasswordUtils.getMD5(passActual))) {
                request.setAttribute("errorPass", "La contrasena actual no es correcta");
            } else if (!passNueva.equals(passNueva2)) {
                request.setAttribute("errorPass", "Las contrasenas nuevas no coinciden");
            } else {
                usuarioDAO.actualizarPassword(usuarioLogado.getIdUsuario(),
                        PasswordUtils.getMD5(passNueva));
                usuarioLogado.setPassword(PasswordUtils.getMD5(passNueva));
                session.setAttribute("usuarioLogado", usuarioLogado);
                request.setAttribute("exitoPass", "Contrasena cambiada correctamente");
            }
        }

        request.getRequestDispatcher("/WEB-INF/vistas/perfil.jsp").forward(request, response);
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
