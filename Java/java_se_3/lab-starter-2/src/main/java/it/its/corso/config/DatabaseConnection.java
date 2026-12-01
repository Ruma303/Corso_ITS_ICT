package it.its.corso.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private DatabaseConnection() {}

    public static Connection h2() throws SQLException {
        String url = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
        return DriverManager.getConnection(url, "sa", "");
    }

    public static Connection pgsql() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/GestioneITS";
        return DriverManager.getConnection(url, "postgres", "password");
    }
}