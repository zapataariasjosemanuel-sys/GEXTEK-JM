package com.gextekjm.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = System.getenv().getOrDefault(
        "DB_URL", "jdbc:postgresql://localhost:5432/gextek_jm"
    );

    private static final String USUARIO = System.getenv().getOrDefault(
        "DB_USERNAME", "gextek_user"
    );

    private static final String CLAVE = System.getenv("GEXTEK_DB_PASSWORD");

    public static Connection getConexion() throws SQLException {
        if (CLAVE == null || CLAVE.isBlank()) {
            throw new SQLException("Falta configurar GEXTEK_DB_PASSWORD");
        }

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL no encontrado", e);
        }

        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}