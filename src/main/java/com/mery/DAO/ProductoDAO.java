package com.mery.DAO;

import com.mery.bd.ConnectionFactory;
import com.mery.models.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Implementación DAO para la tabla 'productos'.
 * Soporta búsqueda con filtros dinámicos.
 */
public class ProductoDAO implements IProductoDAO {

    @Override
    public List<Producto> getAll() {
        return buscar(null);
    }

    @Override
    public Producto getById(int idProducto) {
        String sql = "SELECT p.*, c.Nombre as NombreCategoria FROM productos p JOIN categorias c ON p.IdCategoria = c.IdCategoria WHERE p.IdProducto = ?";
        Connection con = ConnectionFactory.getConnection();
        if (con == null) {
            System.err.println("[ProductoDAO] No se obtuvo conexión a la base de datos al buscar por ID");
            return null;
        }
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapear(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
        return null;
    }

    @Override
    public List<Producto> buscar(Map<String, String> filtros) {
        List<Producto> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT p.*, c.Nombre as NombreCategoria FROM productos p JOIN categorias c ON p.IdCategoria = c.IdCategoria WHERE 1=1");
        List<Object> params = new ArrayList<>();
        // debug: mostrar filtros
        if (filtros != null && !filtros.isEmpty()) {
            System.out.println("[ProductoDAO] filtros recibidos -> " + filtros);
        }

        if (filtros != null) {
            if (filtros.containsKey("nombre") && !filtros.get("nombre").isEmpty()) {
                sql.append(" AND p.Nombre LIKE ?");
                params.add("%" + filtros.get("nombre") + "%");
            }
            if (filtros.containsKey("marca") && !filtros.get("marca").isEmpty()) {
                sql.append(" AND p.Marca LIKE ?");
                params.add("%" + filtros.get("marca") + "%");
            }
            if (filtros.containsKey("idCategoria") && !filtros.get("idCategoria").isEmpty()) {
                sql.append(" AND p.IdCategoria = ?");
                params.add(Integer.parseInt(filtros.get("idCategoria")));
            }
            if (filtros.containsKey("precioMin") && !filtros.get("precioMin").isEmpty()) {
                sql.append(" AND p.Precio >= ?");
                params.add(new java.math.BigDecimal(filtros.get("precioMin")));
            }
            if (filtros.containsKey("precioMax") && !filtros.get("precioMax").isEmpty()) {
                sql.append(" AND p.Precio <= ?");
                params.add(new java.math.BigDecimal(filtros.get("precioMax")));
            }
        }

        sql.append(" ORDER BY p.Nombre");
        Connection con = ConnectionFactory.getConnection();
        if (con == null) {
            System.err.println("[ProductoDAO] No se obtuvo conexión a la base de datos (DataSource nulo)");
        } else {
            try {
                System.out.println("[ProductoDAO] conectando a URL=" + con.getMetaData().getURL());
                PreparedStatement ps = con.prepareStatement(sql.toString());
                for (int i = 0; i < params.size(); i++) {
                    ps.setObject(i + 1, params.get(i));
                }
                System.out.println("[ProductoDAO] ejecutando SQL: " + ps);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
                System.out.println("[ProductoDAO] filas obtenidas: " + lista.size());
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                ConnectionFactory.closeConnection(con);
            }
        }
        return lista;
    }

    /** Mapea un ResultSet a un objeto Producto. */
    private Producto mapear(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("IdProducto"));
        p.setIdCategoria(rs.getInt("IdCategoria"));
        p.setNombre(rs.getString("Nombre"));
        p.setDescripcion(rs.getString("Descripcion"));
        p.setPrecio(rs.getBigDecimal("Precio"));
        p.setMarca(rs.getString("Marca"));
        p.setImagen(rs.getString("Imagen"));
        p.setNombreCategory(rs.getString("NombreCategoria"));
        return p;
    }
}
