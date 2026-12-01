package it.its.esercizi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/* Esercizio 35.1: la lettura di un CSV, con i log al posto dei println */
public class LettoreCatalogo {
    private static final Logger log = LoggerFactory.getLogger(LettoreCatalogo.class);

    record Voce(String codice, String nome, double prezzo) {
    }

    static List<Voce> leggi(Path file) throws IOException {
        log.info("Lettura di {} iniziata", file);
        List<Voce> voci = new ArrayList<>();
        List<String> righe = Files.readAllLines(file, StandardCharsets.UTF_8);
        for (int i = 1; i < righe.size(); i++) { // la riga 0 e' l 'intestazione
            String riga = righe.get(i);
            log.debug("Riga {}: {}", i + 1, riga);
            String[] c = riga.split(";");
            try {
                voci.add(new Voce(c[0], c[1], Double.parseDouble(c[2])));
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                log.warn("Riga {} scartata: '{}'", i + 1, riga);
            }
        }
        log.info("Lettura terminata: voci lette {}, righe scartate {}", voci.size(),
                righe.size() - 1 - voci.size());
        return voci;
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("catalogo.csv");
        Files.write(file, List.of("codice;nome;prezzo", "P01;Mouse;29.50",
                        "P02;Tastiera;n.d.", "P03;Monitor;189.00"),
                StandardCharsets.UTF_8);
        leggi(file);
        Files.delete(file);
    }
}