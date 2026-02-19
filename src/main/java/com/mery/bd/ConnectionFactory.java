package com.mery.bd;

import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class ConnectionFactory {
    
    private static final String DATASOURCE_NAME = "java:comp/env/jdbc/TiendaDB";

    public static Connection getConnection() {
        Connection conexion = null;
        try {
            Context inicialContext = new InitialContext();
            DataSource dataSource = (DataSource) inicialContext.lookup(DATASOURCE_NAME);
            conexion = dataSource.getConnection();
        } catch (NamingException e) {
            System.out.println("Error buscando el DataSource: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error conectando a la BD: " + e.getMessage());
        }
        return conexion;
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}