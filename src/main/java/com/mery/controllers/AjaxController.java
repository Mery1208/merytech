package com.mery.controllers;

import com.mery.DAO.DAOFactory;
import com.mery.DAO.IUsuarioDAO;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controlador Ajax. Responde en JSON a peticiones asíncronas:
 * - accion=checkEmail → comprueba si el email ya existe
 * - accion=nifLetra → calcula la letra del NIF a partir de los números
 */
@WebServlet(name = "AjaxController", urlPatterns = { "/Ajax" })
public class AjaxController extends HttpServlet {

    // Tabla de letras del NIF español
    private static final String LETRAS_NIF = "TRWAGMYFPDXBNJZSQVHLCKE";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        String accion = request.getParameter("accion");
        JsonObject json = new JsonObject();

        if ("checkEmail".equals(accion)) {
            String email = request.getParameter("email");
            IUsuarioDAO dao = DAOFactory.getUsuarioDAO();
            boolean existe = dao.emailExiste(email);
            json.addProperty("disponible", !existe);

        } else if ("nifLetra".equals(accion)) {
            String numeros = request.getParameter("numeros");
            try {
                int num = Integer.parseInt(numeros.trim());
                char letra = LETRAS_NIF.charAt(num % 23);
                json.addProperty("letra", String.valueOf(letra));
            } catch (NumberFormatException e) {
                json.addProperty("error", "Número inválido");
            }
        }

        try (PrintWriter out = response.getWriter()) {
            out.print(json.toString());
        }
    }
}
