package it.its.corso;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.*;

/** Un posto solo dove sta l'indirizzo del database. */
public class Database {

    // h2 su file: il database e' una cartella ./dati accanto al progetto
    private static final String URL      = "jdbc:h2:./dati/corso";
    private static final String UTENTE   = "sa";
    private static final String PASSWORD = "";

    public static Connection apri() throws SQLException {
        return DriverManager.getConnection(URL, UTENTE, PASSWORD);
    }

    /** Ricrea lo schema leggendo schema.sql da src/main/resources. */
    public static void creaSchema() throws Exception {
        String sql;
        try (InputStream in = Database.class.getResourceAsStream("/schema.sql")) {
            sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        try (Connection c = apri(); Statement st = c.createStatement()) {
            for (String comando : sql.split(";")) {
                if (!comando.isBlank()) st.execute(comando);
            }
        }
    }
}
