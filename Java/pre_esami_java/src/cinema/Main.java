package cinema;

import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

import static cinema.Cinema.*;

/*
 * Mostrare i sei film della tabella,
 * la stampa della programmazione,
 * una ricerca che trova e una che non trova,
 * una prenotazione che riesce e tre che falliscono (posti insufficienti, codice inesistente, zero posti),
 * i drammi in ordine di titolo,
 * le statistiche,
 * e la prova che un film con un codice già presente non entra in un HashSet.
 * */

public class Main {

    static void main(String[] args) {

        Map<Genere, List<Film>> mappaGeneri = perGenere();
        Path csv = Path.of("src/cinema/films.csv");

        System.out.println("Lista film:");
        films.forEach(f -> System.out.println("\t" + f));

        System.out.println("\nMappa film ordinati per codice:");
        filmMap.entrySet().forEach(f -> System.out.println("\t" + f));

        System.out.println("\nRicerca film con codice \"F02\": ");
        Optional<Film> ricerca1 = cerca("F02");
        ricerca1.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Film con codice \"F02\" non trovato")
        );

        System.out.println("\nRicerca film con codice \"F10\": ");
        Optional<Film> ricerca2 = cerca("F10");
        ricerca2.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Film con codice \"F10\" non trovato")
        );

        Film nuovo = new Film("F07", "Natale sul Nilo", Genere.COMMEDIA, 135, 20, 8.50);
        System.out.println("\nAggiunta film: " + nuovo);
        aggiungi(nuovo);
        films.forEach(f -> System.out.println("\t" + f));

        System.out.println("\nPrenotazione 10 posti per Film F04");
        prenota("F04", 10);

        System.out.println("\nPrenotazione 10 posti per Film F05");
        prenota("F05", 10);

        System.out.println("\nPrenotazione 10 posti per Film F13");
        prenota("F13", 10);

        System.out.println("\nPrenotazione 10 posti per Film F06");
        prenota("F06", 10);

        System.out.println("\nCreazione liste di film ordinate per genere:");

        mappaGeneri.forEach((genere, lista) -> {
            System.out.println(genere + ":");
            lista.forEach(f -> System.out.println("\t" + f));
        });

        System.out.println("\nDrammi in ordine di titolo: ");
        List<Film> drammiPerTitolo = mappaGeneri.get(Genere.DRAMMA).stream()
                .sorted(Comparator.comparing(Film::getTitolo))
                .collect(Collectors.toList());

        drammiPerTitolo.forEach(f -> System.out.println("\t" + f));

        System.out.println("\nConteggio film per genere:");
        Map<Genere, Long> conteggio = conteggioPerGenere();
        conteggio.forEach((genere, numero) ->
                System.out.println(genere + ": " + numero + " film"));

        System.out.println("\nTop 3 film più costosi:");
        Map<String, Double> top3 = topTre();
        top3.forEach((codice, prezzo) -> {
            System.out.println(codice + ": " + prezzo + "€");
        });

        System.out.printf("\nDurata media dei film: %.2f minuti", durataMedia());

        // * Test HashSet: i duplicati dovranno essere ignorati
        List<Film> duplicati = new ArrayList<>(
                List.of(
                        new Film("F01", "Risate a colazione", Genere.COMMEDIA, 95, 120, 8.50),
                        new Film("F01", "Risate a colazione", Genere.COMMEDIA, 95, 120, 8.50),
                        new Film("F01", "Risate a colazione", Genere.COMMEDIA, 95, 120, 8.50)
                ));
        Set<Film> univoci = new HashSet<>(duplicati);
        System.out.println("Dimensione set di film univoci: " + univoci.size());
        for (Film film : univoci) {
            System.out.println(film);
        }

        // * Statistiche da salvare
        System.out.println("\nStatistiche prezzi film: ");
        DoubleSummaryStatistics statistichePrezzi = films.stream()
                .collect(Collectors.summarizingDouble(Film::getPrezzo));

        System.out.printf("Prezzo minimo: %.2f€%n", statistichePrezzi.getMin());
        System.out.printf("Prezzo massimo: %.2f€%n", statistichePrezzi.getMax());
        System.out.printf("Prezzo medio: %.2f€%n", statistichePrezzi.getAverage());
        System.out.printf("Somma totale prezzi: %.2f€%n", statistichePrezzi.getSum());
        System.out.printf("Numero film: %d%n", statistichePrezzi.getCount());

        System.out.println("\nFilm ordinati per genere, poi durata decrescente:");
        // Rifacciamo tutto per praticare
        Map<Genere, List<Film>> perGenereEDurata = films.stream()
                .sorted(Comparator.comparing(Film::getDurata).reversed()) // ordina PRIMA per durata decrescente
                .collect(Collectors.groupingBy(
                        Film::getGenere,
                        () -> new EnumMap<>(Genere.class),
                        Collectors.toList()
                ));
        perGenereEDurata.forEach((genere, lista) -> {
            System.out.println(genere + ": ");
            lista.forEach(f -> System.out.println("\t" + f.getTitolo() + " | durata: " + f.getDurata() + " minuti"));
        });

        System.out.println("Caricamento da CSV...");
        List<Film> filmsFromCSV = getFilms(csv);
        filmsFromCSV.forEach(f -> System.out.println("\tFilm creato: " + f));
    }
}
