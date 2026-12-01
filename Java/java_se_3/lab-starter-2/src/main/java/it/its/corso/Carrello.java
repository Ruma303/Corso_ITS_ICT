package it.its.corso;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/*  LABORATORIO — questa classe contiene CINQUE bug.
 *  Scrivete i test, e lasciate che li facciano emergere.
 *  Non leggete il codice cercando gli errori: scrivete prima il test.
 */
public class Carrello {

    private static final Logger log = LoggerFactory.getLogger(Carrello.class);

    public static final double SOGLIA_SPEDIZIONE_GRATIS = 50.0;
    public static final double COSTO_SPEDIZIONE = 4.90;

    private final Map<String, Prodotto> righe = new LinkedHashMap<>();

    public void aggiungi(Prodotto p) {
        if (p == null) throw new IllegalArgumentException("Prodotto nullo");
        if (p.getQuantita() == 0) throw new IllegalArgumentException("La quantità non può essere <= 0");

        righe.merge(p.getCodice(), p, (vecchio, nuovo) -> {
            vecchio.setQuantita(vecchio.getQuantita() + nuovo.getQuantita());
            return vecchio;
        });

        log.debug("Aggiunto {} x{} al carrello", p.getCodice(), p.getQuantita());
    }

    public void rimuovi(String codice) {
        righe.remove(codice);
    }

    public int numeroRighe() { return righe.size(); }

    public int pezziTotali() {
        return righe.values().stream().mapToInt(Prodotto::getQuantita).sum();
    }

    public double imponibile() {
        return righe.values().stream().mapToDouble(Prodotto::getTotaleRiga).sum();
    }

    /** Spedizione gratis a partire dalla soglia (soglia inclusa). */
    public double costoSpedizione() {
        if (righe.isEmpty()) return 0;
        return imponibile() >= SOGLIA_SPEDIZIONE_GRATIS ? 0 : COSTO_SPEDIZIONE;
    }

    /** @param percentuale fra 0 e 1 (0.20 = 20%) */
    public double totaleConSconto(double percentuale) {
        if (percentuale < 0 || percentuale > 1.00)
            throw new ScontoNonValidoException("Percentuale fuori range: " + percentuale);
        double scontato = imponibile() * (1 - percentuale);
        log.info("Totale {} dopo sconto del {}%", String.format("%.2f", scontato), (int)(percentuale * 100));
        return scontato + costoSpedizione();
    }

    public List<Prodotto> contenuto() { return new ArrayList<>(righe.values()); }
}
