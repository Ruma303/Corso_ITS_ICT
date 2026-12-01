package it.its.corso.config;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseConnectionTest {

    @Test
    void testConnessioneH2() throws SQLException {
        try (Connection connection = DatabaseConnection.h2()) {
            assertNotNull(connection);
            assertFalse(connection.isClosed());
            assertEquals(
                "H2",
                connection.getMetaData().getDatabaseProductName()
            );
        }
    }

    @Test
    void testConnessionePostgreSQL() throws SQLException {
        try (Connection connection = DatabaseConnection.pgsql()) {
            assertNotNull(connection);
            assertFalse(connection.isClosed());
            assertEquals(
                "PostgreSQL",
                connection.getMetaData().getDatabaseProductName()
            );
        }
    }
}