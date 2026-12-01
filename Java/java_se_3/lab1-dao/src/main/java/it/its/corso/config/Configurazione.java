package it.its.corso.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Legge database.properties una volta sola, all'avvio. */
public class Configurazione {

    private static final Properties VALORI = new Properties();

    static {
        try (InputStream in = Configurazione.class.getResourceAsStream("/database.properties")) {
            if (in == null) throw new IllegalStateException("database.properties non trovato");
            VALORI.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Impossibile leggere database.properties", e);
        }
    }

    public static String get(String chiave) {
        String v = VALORI.getProperty(chiave);
        if (v == null) throw new IllegalStateException("Proprieta' mancante: " + chiave);
        return v;
    }
}
