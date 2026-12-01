package it.its.corso;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

public class Carrello {
    private static final Logger log;
    private static final double SOGLIA_SPEDIZIONE_GRATIS;
    private static final double COSTO_SPEDIZIONE;

    static {
        log = LoggerFactory.getLogger(Carrello.class);
        SOGLIA_SPEDIZIONE_GRATIS = 50.0;
        COSTO_SPEDIZIONE = 4.90;
    }

    private Set prodotti = new LinkedHashSet();
    private final Map<String, Prodotto> righe = new LinkedHashMap<>();

    public static void main(String[] args) {
        Carrello carrello = new Carrello();
        log.trace("Carrello istanziato : {}", carrello);

//        carrello.aggiungi((Prodotto) null);
//        log.trace("Quantità nel carrello: {}", carrello.lunghezza());
//        log.debug("Debug carrello : {}", carrello);

        // errorTest();
        carrello.aggiungi(getProdotti());
        log.debug("Totale carrello: {}€", carrello.imponibile());

    }

    public static List<Prodotto> getProdotti() {
        return new ArrayList<>(
                List.of(
                        new Prodotto("P01", "Mouse", 25.99, 4),
                        new Prodotto("P01", "Mouse wireless", 25.99, 2),
                        new Prodotto("P02", "Tastiera", 19.99, 3),
                        new Prodotto("P04", "Monitor", 225.99, 1),
                        new Prodotto("P05", "Console gaming", 500.22, 1)
                )
        );
    }

    public void aggiungi(Prodotto p) {
        if (p == null) throw new IllegalArgumentException("Prodotto nullo");
        if (p.getQuantita() <= 0) throw new IllegalArgumentException("Quantità non positiva:" + p.getQuantita());
        righe.merge(p.getCodice(), p, (vecchio, nuovo) -> {
            vecchio.setQuantita(vecchio.getQuantita() + nuovo.getQuantita());
            return vecchio;
        });
        log.debug("Aggiunto {} x{} al carrello", p.getCodice(), p.getQuantita());
    }

    public void rimuovi(String codice) {
        Prodotto tolto = righe.remove(codice);
        if (tolto == null) {
            log.warn("Tentata rimozione di un codice assente: {}", codice);
            throw new NoSuchElementException("Codice non nel carrello: " + codice);
        }
    }

    public int numeroRighe() {
        return righe.size();
    }

    public int pezziTotali() {
        return righe.values().stream().mapToInt(Prodotto::getQuantita).sum();
    }

    public double imponibile() {
        return righe.values().stream().mapToDouble(Prodotto::getTotaleRiga).sum();
    }

    /**
     * Spedizione gratis a partire dalla soglia (soglia inclusa).
     */
    public double costoSpedizione() {
        if (righe.isEmpty()) return 0;
        return imponibile() >= SOGLIA_SPEDIZIONE_GRATIS ? 0 : COSTO_SPEDIZIONE;
    }

    /**
     * @param percentuale fra 0 e 1 (0.20 = 20%)
     */
    public double totaleConSconto(double percentuale) {
        if (percentuale < 0 || percentuale > 1)
            throw new ScontoNonValidoException("Percentuale fuori range: " + percentuale);
        double scontato = imponibile() * (1 - percentuale);
        log.info("Totale {} dopo sconto del {}%", String.format("%.2f"
                , scontato), (int)
                (percentuale * 100));
        return scontato + costoSpedizione();
    }

    public List<Prodotto> contenuto() {
        return new ArrayList<>(righe.values());
    }

    public void aggiungi(List<Prodotto> lista) {
        if (lista == null) log.warn("Lista prodotti nulla");
        if (lista.size() <= 0) log.warn("Lista prodotti vuota");
        for (Prodotto p : lista) {
            aggiungi(p);
        }
    }

    public int lunghezza() {
        return prodotti.size();
    }

    private static void errorTest() {
        String testo = "testo";
        try {
            Integer.parseInt(testo);
        } catch (NumberFormatException e) {
            log.error("Conversione da String a integer fallita. " + e.getMessage());
            // Stack trace mantenuto
            log.error("Valore '{}' non convertibile", testo, e);
        }
    }

}
