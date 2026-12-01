package it.its.corso;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DemoLogging {

    private static final Logger log = LoggerFactory.getLogger(DemoLogging.class);

    public static void main(String[] args) {

        log.trace("TRACE: il dettaglio piu' fine. Non si vede: il livello root e' INFO");
        log.debug("DEBUG: utile mentre sviluppo. Non si vede");
        log.info("INFO: il programma sta facendo il suo lavoro");
        log.warn("WARN: qualcosa non va, ma si prosegue");
        log.error("ERROR: qualcosa e' andato storto");

        // messaggi parametrizzati: la stringa si compone SOLO se il livello e' attivo
        String codice = "P01";
        int quantita = 3;
        log.info("Aggiunto {} x{} al carrello", codice, quantita);

        // log di un'eccezione: l'eccezione va come ULTIMO argomento, senza {}
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            log.error("Impossibile convertire il valore ricevuto", e);
        }

        // il Carrello ha livello DEBUG nel logback.xml: i suoi debug si vedono
        Carrello c = new Carrello();
        c.aggiungi(new Prodotto("P01", "Mouse", 29.50, 2));
        c.totaleConSconto(0.10);
    }
}
