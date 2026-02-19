package com.mery.DAO;

import com.mery.bd.ConnectionFactory;
import com.mery.models.LineaPedido;
import com.mery.models.Pedido;
import com.mery.models.Producto;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación DAO para las tablas 'pedidos' y 'lineaspedidos'.
 * Todas las operaciones de escritura usan transacciones.
 */
public class PedidoDAO implements IPedidoDAO {

    @Override
    public Pedido getCarrito(int idUsuario) {
        String sql = "SELECT * FROM pedidos WHERE IdUsuario = ? AND Estado = 'c'";
        Connection con = ConnectionFactory.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Pedido p = new Pedido();
                p.setIdPedido(rs.getInt("IdPedido"));
                p.setFecha(rs.getDate("Fecha"));
                p.setEstado(rs.getString("Estado").charAt(0));
                p.setIdUsuario(rs.getInt("IdUsuario"));
                p.setImporte(rs.getBigDecimal("Importe"));
                p.setIva(rs.getBigDecimal("Iva"));
                p.setLineas(getLineasConProducto(p.getIdPedido()));
                return p;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
        return null;
    }

    @Override
    public int crearCarrito(int idUsuario) {
        String sql = "INSERT INTO pedidos (Fecha, Estado, IdUsuario, Importe, Iva) VALUES (CURDATE(), 'c', ?, 0, 0)";
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
            con.commit();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next())
                return keys.getInt(1);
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
        return -1;
    }

    @Override
    public void addOActualizarLinea(int idPedido, int idProducto, int cantidad) {
        // Comprueba si ya existe la línea
        String sqlCheck = "SELECT IdLinea, Cantidad FROM lineaspedidos WHERE IdPedido = ? AND IdProducto = ?";
        String sqlUpdate = "UPDATE lineaspedidos SET Cantidad = Cantidad + ? WHERE IdLinea = ?";
        String sqlInsert = "INSERT INTO lineaspedidos (IdPedido, IdProducto, Cantidad) VALUES (?, ?, ?)";
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement psCheck = con.prepareStatement(sqlCheck);
            psCheck.setInt(1, idPedido);
            psCheck.setInt(2, idProducto);
            ResultSet rs = psCheck.executeQuery();
            if (rs.next()) {
                int idLinea = rs.getInt("IdLinea");
                PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);
                psUpdate.setInt(1, cantidad);
                psUpdate.setInt(2, idLinea);
                psUpdate.executeUpdate();
            } else {
                PreparedStatement psInsert = con.prepareStatement(sqlInsert);
                psInsert.setInt(1, idPedido);
                psInsert.setInt(2, idProducto);
                psInsert.setInt(3, cantidad);
                psInsert.executeUpdate();
            }
            recalcularImporte(con, idPedido);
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
    public void actualizarCantidad(int idLinea, int cantidad) {
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            // Obtener idPedido de la línea
            PreparedStatement psGet = con.prepareStatement("SELECT IdPedido FROM lineaspedidos WHERE IdLinea = ?");
            psGet.setInt(1, idLinea);
            ResultSet rs = psGet.executeQuery();
            int idPedido = -1;
            if (rs.next())
                idPedido = rs.getInt("IdPedido");

            PreparedStatement ps = con.prepareStatement("UPDATE lineaspedidos SET Cantidad = ? WHERE IdLinea = ?");
            ps.setInt(1, cantidad);
            ps.setInt(2, idLinea);
            ps.executeUpdate();

            if (idPedido != -1)
                recalcularImporte(con, idPedido);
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
    public void eliminarLinea(int idLinea) {
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement psGet = con.prepareStatement("SELECT IdPedido FROM lineaspedidos WHERE IdLinea = ?");
            psGet.setInt(1, idLinea);
            ResultSet rs = psGet.executeQuery();
            int idPedido = -1;
            if (rs.next())
                idPedido = rs.getInt("IdPedido");

            PreparedStatement ps = con.prepareStatement("DELETE FROM lineaspedidos WHERE IdLinea = ?");
            ps.setInt(1, idLinea);
            ps.executeUpdate();

            if (idPedido != -1)
                recalcularImporte(con, idPedido);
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
    public void vaciarCarrito(int idPedido) {
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps = con.prepareStatement("DELETE FROM lineaspedidos WHERE IdPedido = ?");
            ps.setInt(1, idPedido);
            ps.executeUpdate();
            PreparedStatement psReset = con.prepareStatement("UPDATE pedidos SET Importe=0, Iva=0 WHERE IdPedido=?");
            psReset.setInt(1, idPedido);
            psReset.executeUpdate();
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
    public void eliminarPedido(int idPedido) {
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            PreparedStatement ps1 = con.prepareStatement("DELETE FROM lineaspedidos WHERE IdPedido = ?");
            ps1.setInt(1, idPedido);
            ps1.executeUpdate();
            PreparedStatement ps2 = con.prepareStatement("DELETE FROM pedidos WHERE IdPedido = ?");
            ps2.setInt(1, idPedido);
            ps2.executeUpdate();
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
    public void finalizarPedido(int idPedido) {
        Connection con = ConnectionFactory.getConnection();
        try {
            con.setAutoCommit(false);
            // Calcular importe sin IVA (21%)
            String sqlImporte = "SELECT SUM(lp.Cantidad * p.Precio) AS total FROM lineaspedidos lp JOIN productos p ON lp.IdProducto = p.IdProducto WHERE lp.IdPedido = ?";
            PreparedStatement psImporte = con.prepareStatement(sqlImporte);
            psImporte.setInt(1, idPedido);
            ResultSet rs = psImporte.executeQuery();
            BigDecimal total = BigDecimal.ZERO;
            if (rs.next())
                total = rs.getBigDecimal("total");

            BigDecimal iva = total.multiply(new BigDecimal("0.21")).setScale(2, java.math.RoundingMode.HALF_UP);

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE pedidos SET Estado='f', Fecha=CURDATE(), Importe=?, Iva=? WHERE IdPedido=?");
            ps.setBigDecimal(1, total);
            ps.setBigDecimal(2, iva);
            ps.setInt(3, idPedido);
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
    public List<Pedido> getPedidosFinalizados(int idUsuario) {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedidos WHERE IdUsuario = ? AND Estado = 'f' ORDER BY Fecha DESC";
        Connection con = ConnectionFactory.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Pedido p = new Pedido();
                p.setIdPedido(rs.getInt("IdPedido"));
                p.setFecha(rs.getDate("Fecha"));
                p.setEstado(rs.getString("Estado").charAt(0));
                p.setIdUsuario(rs.getInt("IdUsuario"));
                p.setImporte(rs.getBigDecimal("Importe"));
                p.setIva(rs.getBigDecimal("Iva"));
                p.setLineas(getLineasConProducto(p.getIdPedido()));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
        return lista;
    }

    @Override
    public List<LineaPedido> getLineasConProducto(int idPedido) {
        List<LineaPedido> lineas = new ArrayList<>();
        String sql = "SELECT lp.*, p.Nombre, p.Precio, p.Imagen, p.Marca FROM lineaspedidos lp JOIN productos p ON lp.IdProducto = p.IdProducto WHERE lp.IdPedido = ?";
        Connection con = ConnectionFactory.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idPedido);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                LineaPedido lp = new LineaPedido();
                lp.setIdLinea(rs.getInt("IdLinea"));
                lp.setIdPedido(rs.getInt("IdPedido"));
                lp.setIdProducto(rs.getInt("IdProducto"));
                lp.setCantidad(rs.getInt("Cantidad"));
                Producto prod = new Producto();
                prod.setIdProducto(rs.getInt("IdProducto"));
                prod.setNombre(rs.getString("Nombre"));
                prod.setPrecio(rs.getBigDecimal("Precio"));
                prod.setImagen(rs.getString("Imagen"));
                prod.setMarca(rs.getString("Marca"));
                lp.setProducto(prod);
                lineas.add(lp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.closeConnection(con);
        }
        return lineas;
    }

    /**
     * Recalcula el importe y el IVA del pedido. Llamar dentro de una transacción.
     */
    private void recalcularImporte(Connection con, int idPedido) throws SQLException {
        String sql = "SELECT SUM(lp.Cantidad * p.Precio) AS total FROM lineaspedidos lp JOIN productos p ON lp.IdProducto = p.IdProducto WHERE lp.IdPedido = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idPedido);
        ResultSet rs = ps.executeQuery();
        BigDecimal total = BigDecimal.ZERO;
        if (rs.next() && rs.getBigDecimal("total") != null) {
            total = rs.getBigDecimal("total");
        }
        BigDecimal iva = total.multiply(new BigDecimal("0.21")).setScale(2, java.math.RoundingMode.HALF_UP);
        PreparedStatement psUpdate = con.prepareStatement("UPDATE pedidos SET Importe=?, Iva=? WHERE IdPedido=?");
        psUpdate.setBigDecimal(1, total);
        psUpdate.setBigDecimal(2, iva);
        psUpdate.setInt(3, idPedido);
        psUpdate.executeUpdate();
    }
}
