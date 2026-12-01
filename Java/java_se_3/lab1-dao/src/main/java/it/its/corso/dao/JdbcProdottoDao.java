package it.its.corso.dao;

import it.its.corso.config.Configurazione;
import it.its.corso.eccezioni.AccessoDatiException;
import it.its.corso.entity.Prodotto;

import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

/*  LABORATORIO 1 — l'IMPLEMENTAZIONE.
 *  Qui, e SOLO qui, puo' comparire java.sql.
 *
 *  Il primo metodo e' gia' fatto: usatelo come modello.
 *  Notate due cose:
 *     - la connessione arriva da Configurazione, non da una costante nel codice
 *     - la SQLException viene tradotta in AccessoDatiException, che e' unchecked
 */
public class JdbcProdottoDao implements ProdottoDao {

    private Connection apri() throws SQLException {
        return DriverManager.getConnection(
                Configurazione.get("db.url"),
                Configurazione.get("db.utente"),
                Configurazione.get("db.password"));
    }

    private Prodotto daRiga(ResultSet rs) throws SQLException {
        Prodotto p = new Prodotto();
        p.setId(rs.getInt("id"));
        p.setCodice(rs.getString("codice"));
        p.setNome(rs.getString("nome"));
        p.setPrezzo(rs.getBigDecimal("prezzo"));
        p.setGiacenza(rs.getInt("giacenza"));
        int cat = rs.getInt("categoria_id");
        p.setCategoriaId(rs.wasNull() ? null : cat);
        return p;
    }

    // ---------- il modello ----------
    @Override
    public List<Prodotto> tutti() {
        List<Prodotto> risultato = new ArrayList<>();
        try (Connection c = apri();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM prodotto ORDER BY codice")) {
            while (rs.next()) risultato.add(daRiga(rs));
            return risultato;
        } catch (SQLException e) {
            throw new AccessoDatiException("Errore nella lettura del catalogo", e);
        }
    }

    /*  TODO 2 — portate qui i metodi del CRUD':
     *           cercaPerCodice, inserisci, aggiornaPrezzo, elimina.
     *           Ognuno con @Override, e ognuno con il suo catch che traduce
     *           la SQLException in AccessoDatiException con un messaggio utile.
     *
     *  TODO 3 — aggiungete le firme corrispondenti nell'interfaccia.
     */

    public void creaSchema() {
        try (Connection c = apri(); Statement st = c.createStatement()) {
            String sql = new String(getClass().getResourceAsStream("/schema.sql").readAllBytes());
            for (String comando : sql.split(";")) if (!comando.isBlank()) st.execute(comando);
        } catch (Exception e) {
            throw new AccessoDatiException("Impossibile creare lo schema", e);
        }
    }

    public Optional<Prodotto> cercaPerCodice(String codice) throws SQLException {
        String sql = "SELECT * FROM prodotto WHERE codice = ?";
        try (Connection c = apri();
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
    @Override */
    public List<Prodotto> sopraPrezzo(BigDecimal soglia) throws SQLException {
        String sql = "SELECT * FROM prodotto WHERE prezzo > ? ORDER BY prezzo DESC";
        List<Prodotto> risultato = new ArrayList<>();
        try (Connection c = apri();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBigDecimal(1, soglia);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) risultato.add(daRiga(rs));
            }
        }
        return risultato;
    }

    @Override
    public Prodotto inserisci(Prodotto p) {
        String sql = "INSERT INTO prodotto (codice, nome, prezzo, giacenza, categoria_id) VALUES (?,?,?,?,?)";
        try (Connection c = apri();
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
        } catch (SQLException e) {
            throw new AccessoDatiException("Accesso invalido");
        }
        return p;
    }

    @Override
    public boolean aggiornaPrezzo(String codice, BigDecimal nuovoPrezzo) {
        String sql = "UPDATE prodotto SET prezzo = ? WHERE codice = ?";
        try (Connection c = apri();
             PreparedStatement ps = c.prepareStatement(sql);
        ) {
            // L'ordine è della select: quindi prima prezzo e poi codice
            ps.setBigDecimal(1, nuovoPrezzo);
            ps.setString(2, codice);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new AccessoDatiException("Accesso invalido");
        }
    }

    @Override
    public boolean elimina(String codice) {
        String sql = "DELETE FROM prodotto WHERE codice = ?";
        try (Connection c = apri();
             PreparedStatement ps = c.prepareStatement(sql);
        ) {
            ps.setString(1, codice);
            return ps.executeUpdate() == 1; // short hand
        } catch (SQLException e) {
            throw new AccessoDatiException("Accesso invalido");
        }
    }

    @Override
    public void trasferisci(String daCodice, String aCodice, int pezzi) {
        String cerca = "UPDATE prodotto SET giacenza = giacenza + ? WHERE codice = ?";
        Connection c = null;
        try {
            c = apri();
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
            throw new AccessoDatiException("Accesso invalido");
        } finally {
            if (c != null) {
                c.setAutoCommit(true);
                c.close();
            }
        }
    }

}
