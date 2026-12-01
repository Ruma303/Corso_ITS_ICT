package it.its.database;

import java.math.BigDecimal;
import java.sql.*;

public class QueryTest {
    private static String prodottoFormatted(ResultSet rs) throws SQLException {
        return String.format("#%-3d %-6s %-22s %9s  giacenza %4d%n",
                rs.getInt("id"), rs.getString("codice"), rs.getString("nome"),
                rs.getBigDecimal("prezzo"), rs.getInt("giacenza"));
    }

    public static void main(String[] args) {
        try {
            // DBConnectionTest.metaDB();
            // statements();
            // sqlInjection();
            // prepared();
            // nullTrap();

            // * CRUD
            all(); // Debug iniziale
            /*
            System.out.println(
                    inserisciProdotto() == 1
                            ? "Inserimento andato a buon fine"
                            : "Errore nell'inserimento"
            );
            System.out.println(
                    inserisciProdottoSenzaCategoria() == 1
                            ? "Inserimento prodotto senza categoria andato a buon fine"
                            : "Errore nell'inserimento"
            );
            inserisciProdottoConChiaveGenerata();
            System.out.println("Righe inserite tramite batch: " + inserisciProdottiBatch().length);
            System.out.println("Righe aggiornate: " + aggiornaProdotto());
            System.out.println("Esito eliminazione prodotto P007: " + eliminaProdotto(6));
            eliminaProdottiEsauriti();
            eliminaCategoria(3); // ! Errore generato: ci sono altri Prodotto in questa categoria
            all();*/

            // * Transazioni
            trasferisciGiacenza("P001", "P003", 5);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void statements() {
        try (Connection c = DBConnectionTest.apri();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, codice, nome, prezzo, giacenza FROM prodotto ORDER BY prezzo DESC")
        ) {
            while (rs.next()) {                 // parte PRIMA della prima riga
                System.out.printf(prodottoFormatted(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ! TEST SQL INJECTION
    // ! NON ESEGUIRE IN PRODUZIONE
    public static void sqlInjection() throws SQLException {
        try (Connection c = DBConnectionTest.apri();
             Statement st = c.createStatement();
        ) {
            String attacco = "P001' OR '1'='1";
            ResultSet rs = st.executeQuery("SELECT * FROM prodotto WHERE codice = '" + attacco + "'");
            System.out.println("\n!!! Attacco riuscito !!!\nEsfiltrazione dati dal database:\n");
            while (rs.next()) {
                System.out.printf(prodottoFormatted(rs));
            }
        }
    }

    public static void prepared() throws SQLException {
        String sql = "SELECT * FROM prodotto WHERE codice = ?";
        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            // Il parametro, non concatenato alla stringa, viene iniettato
            ps.setString(1, "P001");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.print(prodottoFormatted(rs));
                }
            }
        }
    }

    public static void all() throws SQLException {
        String sql = "SELECT * FROM prodotto";
        try (Connection c = DBConnectionTest.apri();
             Statement st = c.createStatement();
        ) {
            try (ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    System.out.print(prodottoFormatted(rs));
                }
            }
        }
    }

    // ? Non esiste questa stored procedure nel DB. È solo un test
    public static void stored() throws SQLException {
        try (Connection c = DBConnectionTest.apri();
             CallableStatement ct = c.prepareCall("{call GetProductByCodice(?)}")) {
            ct.setInt(1, 5);
            try (ResultSet rs = ct.executeQuery()) {
                while (rs.next()) {
                    System.out.println("Codice: " + rs.getString("codice"));
                }
            }
        }
    }

    public static void nullTrap() throws SQLException {
        try (Connection c = DBConnectionTest.apri();
             Statement st = c.createStatement();
             // TODO: IMPOSTARE MANUALMENTE NULL NELLA COLONNA categoria_id NEL FILE schema.sql
             // ('P001', 'Laptop Pro 14', 1249.00, 12, NULL),
             ResultSet rs = st.executeQuery("SELECT codice, categoria_id FROM prodotto WHERE codice = 'P001'")
        ) {
            rs.next();
            int cat = rs.getInt("categoria_id");
            System.out.println("getInt su un campo che potrebbe essere NULL -> " + cat
                    + "\nPotrebbe essere effettivamente 0 oppure NULL! Non possiamo saperlo!\n");
            System.out.println("rs.wasNull() -> " + rs.wasNull() + " | Da preferire sempre su tipi primitivi!");
        }
    }

    // * CRUD - CREATE
    public static int inserisciProdotto() throws SQLException {
        String sql = "INSERT INTO prodotto (codice, nome, prezzo, giacenza, categoria_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, "P007");
            ps.setString(2, "Webcam HD");
            ps.setBigDecimal(3, new BigDecimal("59.00"));
            ps.setInt(4, 25);
            ps.setInt(5, 2); // categoria ACCESSORI

            int righeInserite = ps.executeUpdate();
            System.out.println("Righe inserite: " + righeInserite);
            return righeInserite;
        }
    }

    public static int inserisciProdottoSenzaCategoria() throws SQLException {
        String sql = "INSERT INTO prodotto (codice, nome, prezzo, giacenza, categoria_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, "P008");
            ps.setString(2, "Prodotto generico");
            ps.setBigDecimal(3, new BigDecimal("9.90"));
            ps.setInt(4, 100);
            ps.setNull(5, Types.INTEGER); // nessuna categoria + tipo di destinazione SQL
            return ps.executeUpdate();
        }
    }

    public static void inserisciProdottoConChiaveGenerata() throws SQLException {
        String sql = "INSERT INTO prodotto (codice, nome, prezzo, giacenza, categoria_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            ps.setString(1, "P009");
            ps.setString(2, "Hub USB-C");
            ps.setBigDecimal(3, new BigDecimal("34.50"));
            ps.setInt(4, 40);
            ps.setNull(5, Types.INTEGER);

            ps.executeUpdate();

            try (ResultSet chiavi = ps.getGeneratedKeys()) {
                if (chiavi.next()) {
                    System.out.println("id assegnato dal database: " + chiavi.getInt(1));
                }
            }
        }
    }

    public static int[] inserisciProdottiBatch() throws SQLException {
        String sql = "INSERT INTO prodotto (codice, nome, prezzo, giacenza, categoria_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, "P010");
            ps.setString(2, "Tappetino mouse");
            ps.setBigDecimal(3, new BigDecimal("12.00"));
            ps.setInt(4, 80);
            ps.setInt(5, 2);
            ps.addBatch();

            ps.setString(1, "P011");
            ps.setString(2, "Supporto laptop");
            ps.setBigDecimal(3, new BigDecimal("45.00"));
            ps.setInt(4, 20);
            ps.setInt(5, 2);
            ps.addBatch();

            int[] righePerOgniInsert = ps.executeBatch();
            System.out.println("Righe inserite totali: " + righePerOgniInsert.length);
            return righePerOgniInsert;
        }
    }

    // * CRUD - UPDATE
    public static int aggiornaProdotto() throws SQLException {
        String sql = "UPDATE prodotto SET nome = ?, prezzo = ?, giacenza = ?, categoria_id = ? WHERE id = ?";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            ps.setString(1, "Laptop Pro 14 (2024)");
            ps.setBigDecimal(2, new BigDecimal("1299.00"));
            ps.setInt(3, 10);
            ps.setInt(4, 1);
            ps.setInt(5, 1); // id del prodotto da aggiornare

            int righeAggiornate = ps.executeUpdate();
            if (righeAggiornate > 0) {
                System.out.println("Prodotto aggiornato con successo.");
            } else {
                System.out.println("Nessun prodotto trovato con id: 1");
            }
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) System.out.println("id prodotto aggiornato: " + keys.getInt(1));
            }
            return righeAggiornate;
        }
    }

    public static int scaricaGiacenza(String codice, int quantitaVenduta) throws SQLException {
        String sql = "UPDATE prodotto SET giacenza = giacenza - ? WHERE codice = ? AND giacenza >= ?";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setInt(1, quantitaVenduta);
            ps.setString(2, codice);
            ps.setInt(3, quantitaVenduta); // evita giacenza negativa

            int righeAggiornate = ps.executeUpdate();
            if (righeAggiornate == 0) {
                System.out.println("Vendita rifiutata: giacenza insufficiente o codice inesistente.");
            }
            return righeAggiornate;
        }
    }

    // * CRUD - DELETE
    public static boolean eliminaProdotto(int id) throws SQLException {
        String sql = "DELETE FROM prodotto WHERE id = ?";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            ps.setInt(1, id);

            int righeEliminate = ps.executeUpdate();
            if (righeEliminate > 0) {
                System.out.println("Prodotto eliminato con successo.");
                return true;
            } else {
                System.out.println("Nessun prodotto trovato con id: " + id);
                return false;
            }
        }
    }

    public static void eliminaProdottiEsauriti() throws SQLException {
        String sql = "DELETE FROM prodotto WHERE giacenza = 0";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            int righeEliminate = ps.executeUpdate();
            System.out.println("Prodotti eliminati: " + righeEliminate);
        }
    }

    public static void eliminaCategoria(int idCategoria) throws SQLException {
        String sql = "DELETE FROM categoria WHERE id = ?";

        try (Connection c = DBConnectionTest.apri();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setInt(1, idCategoria);
            ps.executeUpdate();
        }
    }

    // * Transazioni
    public static void trasferisciGiacenza(String codiceDa, String codiceA, int pezzi) throws SQLException {
        try (Connection c = DBConnectionTest.apri()) {
            c.setAutoCommit(false);
            try {
                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE prodotto SET giacenza = giacenza - ? WHERE codice = ? AND giacenza >= ?")) {
                    ps.setInt(1, pezzi);
                    ps.setString(2, codiceDa);
                    ps.setInt(3, pezzi);
                    int righe = ps.executeUpdate();
                    if (righe == 0) {
                        throw new SQLException("Giacenza insufficiente su " + codiceDa);
                    }
                }

                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE prodotto SET giacenza = giacenza + ? WHERE codice = ?")) {
                    ps.setInt(1, pezzi);
                    ps.setString(2, codiceA);
                    ps.executeUpdate();
                }

                c.commit();
                System.out.println("Trasferimento completato.");

            } catch (SQLException e) {
                c.rollback();
                System.out.println("Trasferimento annullato: " + e.getMessage());
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }
}
