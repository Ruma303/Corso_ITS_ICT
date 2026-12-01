/*  LABORATORIO — analisi di un CSV di vendite
 *
 *  Eseguitelo cosi' com'e' PRIMA di modificare qualcosa: legge il file e si ferma.
 *  Il file vendite.csv e' nella stessa cartella: 15 righe piu' l'intestazione.
 */

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class AnalisiVendite {

    public static void main(String[] args) throws IOException {

        Path csv = Path.of("vendite.csv");

        /*  TODO 2 — leggere il file e costruire la lista di Vendita.
         *  Files.lines(csv, StandardCharsets.UTF_8) dentro un try-with-resources,
         *  poi: skip(1) per l'intestazione, map(Vendita::daRigaCsv), toList().
         */

        try (Stream<String> lines = Files.lines(csv, StandardCharsets.UTF_8)) {
            List<Vendita> vendite = lines.
                    skip(1)
                    .map(Vendita::daRigaCsv)
                    .collect(Collectors.toList());

            System.out.println("Righe lette: " + vendite.size() + "\n");


            //  TODO 3 — fatturato totale.  Suggerimento: mapToDouble(...).sum()

            Double fatturato = vendite.stream().mapToDouble(Vendita::totale).sum();
            System.out.println("Fatturato: " + fatturato + "\n");

            //  TODO 4 — totale per categoria, dal piu' alto al piu' basso.
            //           groupingBy(getCategoria, summingDouble(totale)), poi ordinare
            //           le entry: Map.Entry.<String,Double>comparingByValue().reversed()

            Map<String, Double> totalePerCategoria = vendite.stream()
                    .collect(Collectors.groupingBy(
                            Vendita::getCategoria,
                            Collectors.summingDouble(Vendita::totale)
                    ));

            System.out.println("\nTotale per categoria: " + totalePerCategoria);
            totalePerCategoria.entrySet().stream()
                    .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .forEach(entry ->
                            System.out.printf("%-15s %.2f%n",
                                    entry.getKey(), entry.getValue())
                    );

            //  TODO 5 — i tre prodotti che hanno fatturato di piu'.
            //  Come il TODO 4, ma raggruppando per prodotto, e con limit(3)

            Map<String, Double> piuFatturati = vendite.stream()
                    .limit(3)
                    .collect(Collectors.groupingBy(
                            Vendita::getProdotto,
                            Collectors.summingDouble(Vendita::totale)
                    ));

            System.out.println("\nVendite con più fatturato: " + piuFatturati.size() + "\n");
            piuFatturati.entrySet().stream()
                    .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .forEach(entry -> System.out.printf("%-15s %.2f%n",
                            entry.getKey(), entry.getValue()));


            //  TODO 6 — prezzo medio per categoria.  averagingDouble(getPrezzo)

            Map<String, Double> mediaPerCategoria = vendite.stream()
                    .collect(Collectors.groupingBy(
                            Vendita::getCategoria,
                            Collectors.averagingDouble(Vendita::getPrezzo))
                    );

            System.out.println("\nPrezzo medio per categoria: " + mediaPerCategoria.size() + "\n");
            mediaPerCategoria.entrySet().stream()
                    .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .forEach(entry -> System.out.printf("%-15s %.2f%n",
                            entry.getKey(), entry.getValue()));

            //  TODO 7 — quante vendite per categoria.  counting()

            Map<String, Integer> venditePerCategoria = vendite.stream()
                    .collect(Collectors.groupingBy(
                            Vendita::getCategoria,
                            Collectors.summingInt(Vendita::getQuantita))
                    );

            System.out.println("\nVendite per categoria: " + venditePerCategoria.size() + "\n");
            venditePerCategoria.entrySet().stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                    .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

            //  TODO 8 — la vendita singola piu' alta.
            //           max(Comparator.comparingDouble(Vendita::totale)) restituisce
            //           un Optional: usate ifPresent

            vendite.stream()
                    .max(Comparator.comparingDouble(Vendita::totale))
                    .ifPresent(v -> System.out.println("\nVendita più alta: " + v));

            //  BONUS — scrivete un report.csv con "categoria;fatturato".
            //          Files.write(Path.of("report.csv"), listaDiStringhe, StandardCharsets.UTF_8)

            List<String> righeReport = new ArrayList<>();

            // Intestazione
            righeReport.add("categoria;fatturato");

            // Conversione della Map in righe CSV
            totalePerCategoria.entrySet().stream()
                    .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .map(entry -> entry.getKey() + ";" + entry.getValue())
                    .forEach(righeReport::add);

            // Scrittura del file
            Files.write(
                    Path.of("report.csv"),
                    righeReport,
                    StandardCharsets.UTF_8
            );

        } catch (IOException err) {
            System.err.printf("%n[%s]: %s%n", err.getClass().getSimpleName(), err.getMessage());
        }
    }
}