package com.mery.DAO;

import com.mery.bd.ConnectionFactory;
import com.mery.models.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación DAO para la tabla 'usuarios'.
 * Todas las operaciones de escritura usan transacciones.
 */
public class UsuarioDAO implements IUsuarioDAO {

    @Override
    public void registrarUsuario(Usuario u) {
        String sql = "INSERT INTO usuarios (Email, Password, Nombre, Apellidos, NIF, Telefono, Direccion, CodigoPostal, Localidad, Provincia, Avatar, UltimoAcceso) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getEmail());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getNombre());
            ps.setString(4, u.getApellidos());
            ps.setString(5, u.getNif());
            ps.setString(6, u.getTelefono());
            ps.setString(7, u.getDireccion());
            ps.setString(8, u.getCodigoPostal());
            ps.setString(9, u.getLocalidad());
            ps.setString(10, u.getProvincia());
            ps.setString(11, u.getAvatarRuta() != null ? u.getAvatarRuta() : "default.jpg");
            ps.executeUpdate();
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null)
                    con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
    }

    @Override
    public Usuario getUsuarioByEmail(String email) {
        String sql = "SELECT * FROM usuarios WHERE Email = ?";
        Connection con = ConnectionFactory.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearUsuario(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
        return null;
    }

    @Override
    public boolean emailExiste(String email) {
        return getUsuarioByEmail(email) != null;
    }

    @Override
    public List<Usuario> getUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        Connection con = ConnectionFactory.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearUsuario(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
        return lista;
    }

    @Override
    public void actualizarPerfil(Usuario u) {
        String sql = "UPDATE usuarios SET Nombre=?, Apellidos=?, Telefono=?, Direccion=?, CodigoPostal=?, Localidad=?, Provincia=?, Avatar=? WHERE IdUsuario=?";
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellidos());
            ps.setString(3, u.getTelefono());
            ps.setString(4, u.getDireccion());
            ps.setString(5, u.getCodigoPostal());
            ps.setString(6, u.getLocalidad());
            ps.setString(7, u.getProvincia());
            ps.setString(8, u.getAvatarRuta());
            ps.setInt(9, u.getIdUsuario());
            ps.executeUpdate();
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null)
                    con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
    }

    @Override
    public void actualizarPassword(int idUsuario, String nuevaPassword) {
        String sql = "UPDATE usuarios SET Password=? WHERE IdUsuario=?";
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nuevaPassword);
            ps.setInt(2, idUsuario);
            ps.executeUpdate();
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null)
                    con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
    }

    @Override
    public void actualizarUltimoAcceso(int idUsuario) {
        String sql = "UPDATE usuarios SET UltimoAcceso=NOW() WHERE IdUsuario=?";
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null)
                    con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
    }

    /** Mapea un ResultSet a un objeto Usuario. */
    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("IdUsuario"));
        u.setEmail(rs.getString("Email"));
        u.setPassword(rs.getString("Password"));
        u.setNombre(rs.getString("Nombre"));
        u.setApellidos(rs.getString("Apellidos"));
        u.setNif(rs.getString("NIF"));
        u.setTelefono(rs.getString("Telefono"));
        u.setDireccion(rs.getString("Direccion"));
        u.setCodigoPostal(rs.getString("CodigoPostal"));
        u.setLocalidad(rs.getString("Localidad"));
        u.setProvincia(rs.getString("Provincia"));
        u.setUltimoAcceso(rs.getTimestamp("UltimoAcceso"));
        u.setAvatarRuta(rs.getString("Avatar"));
        return u;
    }
}