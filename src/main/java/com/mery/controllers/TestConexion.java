package com.mery.controllers;

import com.mery.bd.ConnectionFactory;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "TestConexion", urlPatterns = {"/TestConexion"})
public class TestConexion extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Test de Conexión</title></head>");
            out.println("<body>");
            out.println("<h1>Prueba de Conexión a Docker MySQL</h1>");
            out.println("<hr>");
            
            Connection conexion = null;
            try {
                // Intentamos conectar
                conexion = ConnectionFactory.getConnection();
                
                if (conexion != null) {
                    out.println("<h2 style='color:green'>CONEXIÓN EXITOSA!</h2>");
                    out.println("<p>Se ha conectado correctamente a la base de datos 'tienda_on_line'.</p>");
                    out.println("<p><strong>Detalles:</strong> " + conexion.getMetaData().getURL() + "</p>");
                } else {
                    out.println("<h2 style='color:red'> ERROR: La conexión es nula</h2>");
                }
                
            } catch (Exception e) {
                out.println("<h2 style='color:red'> EXCEPCIÓN</h2>");
                out.println("<p>Error: " + e.getMessage() + "</p>");
                e.printStackTrace(out); 
            } finally {
                ConnectionFactory.closeConnection(conexion);
            }
            
            out.println("</body>");
            out.println("</html>");
        }
    }
}