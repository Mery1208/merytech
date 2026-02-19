package com.mery.controllers;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * MediaServlet - sirve imágenes guardadas fuera del WAR.
 * Las imágenes se almacenan en user.home/merytech_uploads/
 * divididas en subcarpetas: productos/ y avatares/
 *
 * Uso en JSP: <img src=
 * "${pageContext.request.contextPath}/media?tipo=producto&nombre=archivo.jpg">
 * <img src=
 * "${pageContext.request.contextPath}/media?tipo=avatar&nombre=archivo.jpg">
 */
@WebServlet(name = "MediaServlet", urlPatterns = { "/media" })
public class MediaServlet extends HttpServlet {

    // Ruta base donde se guardan las imágenes (misma que PerfilController y
    // RegistroController)
    private static final String RUTA_BASE = System.getProperty("user.home") + File.separator + "merytech_uploads";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String tipo = req.getParameter("tipo"); // "producto" o "avatar"
        String nombre = req.getParameter("nombre"); // nombre del archivo

        // Validaciones básicas
        if (tipo == null || nombre == null || nombre.contains("..")) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        // Construir ruta del archivo
        String subcarpeta = tipo.equals("avatar") ? "avatares" : "productos";
        File archivo = new File(RUTA_BASE + File.separator + subcarpeta, nombre);

        if (!archivo.exists() || !archivo.isFile()) {
            // Enviar imagen por defecto si no existe
            File defecto = new File(RUTA_BASE, "default.jpg");
            if (!defecto.exists()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            archivo = defecto;
        }

        // Detectar MIME type
        String mime = getServletContext().getMimeType(archivo.getName());
        if (mime == null)
            mime = "application/octet-stream";

        resp.setContentType(mime);
        resp.setContentLengthLong(archivo.length());
        resp.setHeader("Cache-Control", "public, max-age=86400"); // cache 1 día

        // Enviar bytes al navegador
        try (FileInputStream in = new FileInputStream(archivo);
                OutputStream out = resp.getOutputStream()) {

            byte[] buffer = new byte[8192];
            int bytes;
            while ((bytes = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytes);
            }
        }
    }
}
