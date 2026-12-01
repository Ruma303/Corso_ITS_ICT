package it.its.corso;

import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

/*  LABORATORIO — un CRUD completo su prodotto.
 *
 *  Il primo metodo è gia' scritto: usatelo come modello.
 *  Regole, sempre:
 *    - try-with-resources su Connection, PreparedStatement e ResultSet
 *    - PreparedStatement con i ?, MAI concatenazione di stringhe
 */

public class ProdottoDao {

    /**
     * Il mapping sta in un posto solo: una riga del ResultSet diventa un Prodotto.
     */
    private Prodotto daRiga(ResultSet rs) throws SQLException {
        Prodotto p = new Prodotto();
        p.setId(rs.getInt("id"));
        p.setCodice(rs.getString("codice"));
        p.setNome(rs.getString("nome"));
        p.setPrezzo(rs.getBigDecimal("prezzo"));
        p.setGiacenza(rs.getInt("giacenza"));
        int cat = rs.getInt("categoria_id");
        p.setCategoriaId(rs.wasNull() ? null : cat);      // attenzione al NULL
        return p;
    }

    // ---------- READ: gia' fatto, e' il modello ----------
    public List<Prodotto> tutti() throws SQLException {
        String sql = "SELECT * FROM prodotto ORDER BY codice";
        List<Prodotto> risultato = new ArrayList<>();
        try (Connection c = Database.apri();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) risultato.add(daRiga(rs));
        }
        return risultato;
    }

    /*  TODO 1 — cercaPerCodice(String codice) -> Optional<Prodotto>
     *  SELECT * FROM prodotto WHERE codice = ?
     *  Se la riga c'e' restituite Optional.of(daRiga(rs)), altrimenti Optional.empty().
     */
    public Optional<Prodotto> cercaPerCodice(String codice) throws SQLException {
        String sql = "SELECT * FROM prodotto WHERE codice = ?";
        try (Connection c = Database.apri();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, codice);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(daRiga(rs));
                } else {
                    return Optional.empty();
                }
            }
        }
    }

    /*  TODO 2 — sopraPrezzo(BigDecimal soglia) -> List<Prodotto>
     *  SELECT * FROM prodotto WHERE prezzo > ? ORDER BY prezzo DESC
     */
    public List<Prodotto> sopraPrezzo(BigDecimal soglia) throws SQLException {
        String sql = "SELECT * FROM prodotto WHERE prezzo > ? ORDER BY prezzo DESC";
        List<Prodotto> risultato = new ArrayList<>();
        try (Connection c = Database.apri();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBigDecimal(1, soglia);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) risultato.add(daRiga(rs));
            }
        }
        return risultato;
    }

    /*  TODO 3 — inserisci(Prodotto p) -> Prodotto
     *  INSERT INTO prodotto (codice, nome, prezzo, giacenza, categoria_id) VALUES (?,?,?,?,?)
     *  Usate prepareStatement(sql, Statement.RETURN_GENERATED_KEYS) e poi getGeneratedKeys()
     *  per leggere l'id che il database ha assegnato, e metterlo nell'oggetto.
     *  Attenzione: se categoriaId e' null serve ps.setNull(5, Types.INTEGER).
     */
    public Prodotto inserisci(Prodotto p) throws SQLException {
        String sql = "INSERT INTO prodotto (codice, nome, prezzo, giacenza, categoria_id) VALUES (?,?,?,?,?)";
        try (Connection c = Database.apri();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getCodice());
            ps.setString(2, p.getNome());
            ps.setBigDecimal(3, p.getPrezzo());
            ps.setInt(4, p.getGiacenza());
            if (p.getCategoriaId() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, p.getCategoriaId());
            }
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setId(rs.getInt(1));
                }
            }
        }
        return p;
    }

    /*  TODO 4 — aggiornaPrezzo(String codice, BigDecimal nuovoPrezzo) -> boolean
     *  UPDATE prodotto SET prezzo = ? WHERE codice = ?
     *  executeUpdate() restituisce quante righe ha toccato: restituite true se e' 1.
     */
    public boolean aggiornaPrezzo(String codice, BigDecimal nuovoPrezzo) throws SQLException {
        String sql = "UPDATE prodotto SET prezzo = ? WHERE codice = ?";
        try (Connection c = Database.apri();
             PreparedStatement ps = c.prepareStatement(sql);
        ) {
            // L'ordine è della select: quindi prima prezzo e poi codice
            ps.setBigDecimal(1, nuovoPrezzo);
            ps.setString(2, codice);
            return ps.executeUpdate() == 1;
        }
    }

    /*  TODO 5 — elimina(String codice) -> boolean
     *  DELETE FROM prodotto WHERE codice = ?
     */
    public boolean elimina(String codice) throws SQLException {
        String sql = "DELETE FROM prodotto WHERE codice = ?";
        try (Connection c = Database.apri();
             PreparedStatement ps = c.prepareStatement(sql);
        ) {
            ps.setString(1, codice);
            return ps.executeUpdate() == 1; // short hand
        }
    }

    /*  TODO 6 (bonus) — trasferisci(String daCodice, String aCodice, int pezzi)
     *  Sposta pezzi da un prodotto all'altro: o tutte e due le righe, o nessuna.
     *    - UNA sola Connection per tutta l'operazione
     *    - c.setAutoCommit(false) all'inizio
     *    - se executeUpdate() non restituisce 1, lanciate SQLException
     *    - c.commit() se e' andato tutto bene, c.rollback() nel catch
     *  Qui il try-with-resources sulla Connection non basta: serve il try/catch/finally.
     */
    public void trasferisci(String daCodice, String aCodice, int pezzi) throws SQLException {
        String cerca = "UPDATE prodotto SET giacenza = giacenza + ? WHERE codice = ?";
        Connection c = null;
        try {
            c = Database.apri();
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(cerca)) {
                // Prima query
                ps.setInt(1, -pezzi);
                ps.setString(2, daCodice);
                if (ps.executeUpdate() != 1) throw new SQLException("Codice non trovato " + daCodice);

                // Seconda query
                ps.setInt(1, pezzi);
                ps.setString(2, aCodice);
                if (ps.executeUpdate() != 1) throw new SQLException("Codice non trovato " + aCodice);

            }
            // Invia le query
            c.commit();
        } catch (SQLException e) {
            if (c != null) c.rollback();
            throw e;
        } finally {
            if (c != null) {
                c.setAutoCommit(true);
                c.close();
            }
        }
    }
}
