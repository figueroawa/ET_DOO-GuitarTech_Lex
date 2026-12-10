package com.figueroawa.guitartech.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Para usar en laboratorios DUOC:
    // private static final String URL = "jdbc:oracle:thin:@localhost:1521:ORCL";

    private static final String URL = "jdbc:oracle:thin:@localhost:1521/FREEPDB1";
    private static final String USER = "usuario_desarrollador";
    private static final String PASSWORD = "Oracle12345";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
