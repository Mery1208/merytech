package com.mery.DAO;

import com.mery.bd.ConnectionFactory;
import com.mery.models.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación DAO para la tabla 'categorias'.
 */
public class CategoriaDAO implements ICategoriaDAO {

    @Override
    public List<Categoria> getAll() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categorias ORDER BY Nombre";
        Connection con = ConnectionFactory.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("IdCategoria"));
                c.setNombre(rs.getString("Nombre"));
                c.setImagen(rs.getString("Imagen"));
                lista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
        return lista;
    }

    @Override
    public Categoria getById(int idCategoria) {
        String sql = "SELECT * FROM categorias WHERE IdCategoria = ?";
        Connection con = ConnectionFactory.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idCategoria);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("IdCategoria"));
                c.setNombre(rs.getString("Nombre"));
                c.setImagen(rs.getString("Imagen"));
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
        return null;
    }
}
