package cinema;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
* Cinema: i film in una Map con il codice come chiave, nell’ordine di inserimento;
* aggiungi;
* cerca(codice) che restituisce un Optional<Film>;
* prenota(codice, posti) che lancia l’eccezione se il codice non esiste;
* perGenere(Genere) ordinato per titolo con una Stream;
* conteggioPerGenere() con le chiavi in ordine;
* topTre() per prezzo;
* durataMedia().
* Nel main: i sei film della tabella, la stampa della programmazione, una ricerca che trova e una
che non trova, una prenotazione che riesce e tre che falliscono (post insufficienti, codice
inesistente, zero posti), i drammi in ordine di titolo, le statistiche, e la prova che un film con un
codice già presente non entra in un HashSet.
* */
public class Cinema {

    static List<Film> films = getFilms();
    static Map<String, Film> filmMap = getFilmMap(films);
    static Supplier<Integer> numeroFilm = films::size;

    static List<Film> getFilms() {
        return new ArrayList<>(
                List.of(
                        new Film("F01", "Risate a colazione", Genere.COMMEDIA, 95, 120, 8.50),
                        new Film("F02", "La notte lunga", Genere.HORROR, 110, 80, 9.00),
                        new Film("F03", "Il ponte", Genere.DRAMMA, 130, 60, 10.50),
                        new Film("F04", "Volpi e lepri", Genere.ANIMAZIONE, 85, 150, 7.00),
                        new Film("F05", "Amici per caso", Genere.COMMEDIA, 100, 2, 8.00),
                        new Film("F06", "Ultimo treno", Genere.DRAMMA, 120, 0, 10.00)
                ));
    }

    static List<Film> getFilms(Path path) {
        try (Stream<String> lines = Files.lines(path)) {
            return lines
                    .skip(1) // Saltiamo l'intestazione
                    .map(riga -> riga.split(","))
                    .map(values -> {
                        try {
                            if (values.length < 6) {
                                throw new IllegalArgumentException("Numero di campi insufficiente");
                            }
                            String codice = values[0];
                            String titolo = values[1];
                            Genere genere = Genere.valueOf(values[2].trim());
                            Integer durata = Integer.parseInt(values[3].trim());
                            Integer posti = Integer.parseInt(values[4].trim());
                            Double prezzo = Double.parseDouble(values[5].trim());
                            return new Film(codice, titolo, genere, durata, posti, prezzo);
                        } catch (IllegalArgumentException e) {
                            System.err.println("Riga CSV malformata: \"" + String.join(",", values)
                                    + "\" | Causa: " + e.getMessage());
                            return null;
                        }
                    })
                    .filter(Objects::nonNull) // scarta i Film non creati (righe malformate)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return List.of();
    }

    // TODO: completa
    static void saveToCSV() {
        if (films.size() <= 0) {
            System.out.println("Non ci sono film da salvare");
            return;
        }

        List<String> columns = new ArrayList<>(
                List.of("codice", "titolo", "genere", "prezzo", "durata", "posti")
        );

        try (Stream<String> lines = Files.lines(Paths.get("cinema/film.csv"))) {

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    static Map<String, Film> getFilmMap(List<Film> films) {
        return films.stream()
                .sorted(Comparator.comparing(Film::getCodice))
                .collect(Collectors.toMap(
                        Film::getCodice,
                        film -> film,
                        (f1, f2) -> f1,
                        LinkedHashMap::new
                ));
    }

    static void aggiungi(Film nuovo) {
        filmMap.put(nuovo.getCodice(), nuovo);
    }

    static Optional<Film> cerca(String codice) {
        return Optional.ofNullable(filmMap.get(codice));
    }

    static void prenota(String codice, int posti) {
        Optional<Film> film = cerca(codice);
        if (film.isPresent()) {
            Film trovato = film.get();
            try {
                trovato.prenota(posti);
            } catch (IllegalArgumentException e) {
                System.out.println("\t[" + e.getClass().getSimpleName() + "] " + e.getMessage() + " | Causa: " + e.getCause());
            }
            System.out.printf("Prenotati %d posti per il film con codice \"%s\"%n", posti, codice);
        } else {
            System.out.printf("Film con codice \"%s\" non trovato%n", codice);
        }
    }

    static EnumMap<Genere, List<Film>> perGenere() {
        return films.stream()
                .collect(Collectors.groupingBy(
                        Film::getGenere, // Function <T, R> (Classifier) trasforma T (Film) in R (Genere)
                        () -> new EnumMap<>(Genere.class), // Supplier che genera la collection finale
                        Collectors.toList() // Collettore di valori, dice come raccogliere i valori di ogni chiave
                ));
    }

    static Map<Genere, Long> conteggioPerGenere() {
        return films.stream()
                .collect(Collectors.groupingBy(
                        Film::getGenere,
                        () -> new EnumMap<>(Genere.class),
                        Collectors.counting()
                ));
    }

    static Map<String, Double> topTre() {
        return films.stream()
                .sorted(Comparator.comparing(Film::getPrezzo).reversed()) // prezzo decrescente
                .limit(3)                                                  // solo i primi 3
                .collect(Collectors.toMap(
                        Film::getCodice,     // chiave
                        Film::getPrezzo,     // valore
                        (f1, f2) -> f1,      // merge function (richiesta se specifichi mapFactory)
                        LinkedHashMap::new   // per mantenere l'ordine di inserimento (= ordine di prezzo)
                ));
    }

    static Double durataMedia() {
        try {
            Integer durataTotaleFilm = films.stream()
                    .map(Film::getDurata)
                    .reduce(0, Integer::sum);
            return (double) durataTotaleFilm / numeroFilm.get();
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }
        return null;
    }
}
