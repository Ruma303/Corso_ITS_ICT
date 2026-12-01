import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class AnalisiVendite {

    public static void main(String[] args) throws IOException {

        Path csv = Path.of("vendite.csv");

       //2
        List<Vendita> vendite;
        try (Stream<String> righe = Files.lines(csv, StandardCharsets.UTF_8)) {
            vendite = righe.skip(1)                       // salta l'intestazione
                           .filter(r -> !r.isBlank())
                           .map(Vendita::daRigaCsv)
                           .toList();
        }
        System.out.println("Righe lette: " + vendite.size() + "\n");

        // 3 — fatturato totale
        double fatturato = vendite.stream().mapToDouble(Vendita::totale).sum();
        System.out.printf("Fatturato totale: %.2f euro%n%n", fatturato);

        // 4 — totale per categoria, ordinato dal piu' alto
        System.out.println("=== TOTALE PER CATEGORIA ===");
        vendite.stream()
               .collect(Collectors.groupingBy(Vendita::getCategoria, Collectors.summingDouble(Vendita::totale)))
               .entrySet().stream()
               .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
               .forEach(e -> System.out.printf("%-12s %10.2f%n", e.getKey(), e.getValue()));

        // 5 — i tre prodotti che hanno fatturato di piu'
        System.out.println("\n=== TOP 3 PRODOTTI ===");
        vendite.stream()
               .collect(Collectors.groupingBy(Vendita::getProdotto, Collectors.summingDouble(Vendita::totale)))
               .entrySet().stream()
               .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
               .limit(3)
               .forEach(e -> System.out.printf("%-20s %10.2f%n", e.getKey(), e.getValue()));

        // 6 — prezzo medio per categoria
        System.out.println("\n=== PREZZO MEDIO PER CATEGORIA ===");
        vendite.stream()
               .collect(Collectors.groupingBy(Vendita::getCategoria, Collectors.averagingDouble(Vendita::getPrezzo)))
               .forEach((c, m) -> System.out.printf("%-12s %10.2f%n", c, m));

        // 7 — quante vendite per categoria
        System.out.println("\n=== NUMERO DI VENDITE PER CATEGORIA ===");
        System.out.println(vendite.stream()
                .collect(Collectors.groupingBy(Vendita::getCategoria, Collectors.counting())));

        //  — pezzi venduti in totale, e statistiche
        System.out.println("\n=== PEZZI ===");
        IntSummaryStatistics st = vendite.stream().mapToInt(Vendita::getQuantita).summaryStatistics();
        System.out.println("totale " + st.getSum() + "  min " + st.getMin()
                           + "  max " + st.getMax() + "  media " + String.format("%.2f", st.getAverage()));

        // 8 — la vendita singola piu' alta
        vendite.stream()
               .max(Comparator.comparingDouble(Vendita::totale))
               .ifPresent(v -> System.out.println("\nVendita singola piu' alta:\n" + v));

        // BONUS — scrivere il report
        Path report = Path.of("report.csv");
        List<String> out = new ArrayList<>();
        out.add("categoria;fatturato");
        vendite.stream()
               .collect(Collectors.groupingBy(Vendita::getCategoria, Collectors.summingDouble(Vendita::totale)))
               .forEach((c, t) -> out.add(String.format(Locale.US, "%s;%.2f", c, t)));
               
        Files.write(report, out, StandardCharsets.UTF_8);
        System.out.println("\nScritto report.csv:");
        Files.readAllLines(report).forEach(r -> System.out.println("   " + r));
    }
}
