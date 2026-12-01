package warehouse.config;

import warehouse.product.exceptions.FileException;
import warehouse.product.models.Prodotto;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CSVConnection {

final static private Path PATH = Path.of("src/warehouse/products.csv");

    static public List<Prodotto> load() {
        if (Files.notExists(PATH)) {
            throw new FileException();
        }

        // Leggere tutte le righe da CSV
        try (Stream<String> lines = Files.lines(PATH)) {
            return lines
                    .skip(1) // Salta l'intestazione (header: codice,prezzo,descrizione...)
                    .filter(line -> !line.isBlank()) // Evita righe vuote
                    .map(Prodotto::csvLineToObj) // Factory method che converte la stringa in oggetto
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

//    static public void save(List<IProdotto> prodotti) {
//        List<String> lines = new ArrayList<>();
//
//        // Aggiungiamo l'intestazione del CSV
//        lines.add("codice,prezzo,descrizione,disponibile,pesoKg");
//
//        // Convertiamo ogni prodotto nella sua stringa CSV (es. implementando un metodo objToCsv())
//        for (IProdotto p : prodotti) {
//            lines.add(p.objToLine());
//        }
//
//        try {
//            // Scrive tutte le righe nel file in un sol colpo
//            Files.write(PATH, lines);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
}
