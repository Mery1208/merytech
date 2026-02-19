package com.mery.events;

import com.mery.DAO.CategoriaDAO;
import com.mery.DAO.ICategoriaDAO;
import com.mery.models.Categoria;
import java.util.List;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * Listener de contexto. Al arrancar la aplicación, carga todas las categorías
 * de la BD y las almacena en el atributo de contexto 'listaCategorias'.
 * Así están disponibles en todas las JSPs sin consultar la BD en cada petición.
 */
@WebListener
public class CategoriasListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            ICategoriaDAO categoriaDAO = new CategoriaDAO();
            List<Categoria> categorias = categoriaDAO.getAll();
            ServletContext ctx = sce.getServletContext();
            ctx.setAttribute("listaCategorias", categorias);
            System.out.println("MeryTech: " + categorias.size() + " categorías cargadas en contexto.");
        } catch (Exception e) {
            // Si la BD no está disponible al arrancar, la app sigue funcionando
            // Las categorías se mostrarán vacías hasta que se reinicie la app
            System.err.println("MeryTech: No se pudieron cargar las categorías: " + e.getMessage());
            sce.getServletContext().setAttribute("listaCategorias", new java.util.ArrayList<>());
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("MeryTech: Aplicación detenida.");
    }
}
