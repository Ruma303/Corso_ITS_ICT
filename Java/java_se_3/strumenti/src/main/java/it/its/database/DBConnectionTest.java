package it.its.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionTest {

    // h2 su file: il database è una cartella ./dati accanto al progetto
    private static final String DB_URL = "jdbc:h2:file:./data/java3;INIT=RUNSCRIPT FROM 'classpath:data/schema.sql'";
    private static final String UTENTE = "sa";
    private static final String PASSWORD = "";

    public static Connection apri() throws SQLException {
        return DriverManager.getConnection(DB_URL, UTENTE, PASSWORD);
    }

    public static void metaDB() throws SQLException {
        try (Connection c = DBConnectionTest.apri()) {
            DatabaseMetaData meta = null;
            try {
                meta = c.getMetaData();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            try {
                System.out.println(meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            try {
                System.out.println("driver: " + meta.getDriverName());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch (SQLException e) {
            System.out.println("SQL Status: " + e.getSQLState());
            System.out.println("Database Error: " + e.getErrorCode());
            throw new RuntimeException(e);
        }
    }
}