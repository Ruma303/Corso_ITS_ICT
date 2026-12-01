package warehouse.use_cases;

import warehouse.product.collections.ProdottiList;
import warehouse.product.collections.ProdottiMap;
import warehouse.product.collections.ProdottiSet;
import warehouse.product.models.Prodotto;

import java.util.*;
import java.util.stream.Collectors;

public class Comparazioni {
    static void main(String[] args) {
        Map<String, Prodotto> mapProdotti = ProdottiMap.generateProdottiMap();
        // Utilizzo di Comparator con lambda

        // ! Non è possibile fare stream sulle mappe
        // Map<Double, IProdotto> prodottiOrdPrezzo = mapProdotti.stream()

        // * Su set e liste si può effettuare lo stream
        Set<Prodotto> setProdotti = ProdottiSet.generateSetProdotti();

        // * Utilizziamo le List perché mantengono l'ordine, a differenza dei Set
        List<Prodotto> prodottiOrdPrezzo = setProdotti.stream()
                .sorted((p1, p2) -> Double.compare(p1.getPrezzoFinale(), p2.getPrezzoFinale()))
                .collect(Collectors.toList()); // Converte lo stream in una List ordinata

        // Stampiamo la lista ordinata
        System.out.printf("%n%nOrdinamento per prezzo%n%n");
        prodottiOrdPrezzo.forEach(System.out::println);
        // ? Sintassi method reference, uguale a .forEach(p -> System.out.println(p))

        // In alternativa si può usare un TreeSet che mantiene l'ordine
        // Creiamo il TreeSet passando direttamente un Comparator basato sul prezzo ivato
        TreeSet<Prodotto> treeProdOrdPrezzoIvato = new TreeSet<>(
                (p1, p2) -> Double.compare(p1.getPrezzoIvato(), p2.getPrezzoIvato())
        );
        // Aggiungendo gli elementi, il TreeSet li ordinerà automaticamente per prezzo!
        treeProdOrdPrezzoIvato.addAll(setProdotti);

        System.out.printf("%n%nOrdinamento prezzo ivato%n%n");
        treeProdOrdPrezzoIvato.forEach(p -> {
            System.out.printf("\t- Codice %-3s: prezzo ivato: %4.2f€%n", p.getCodice(), p.getPrezzoIvato());
        });

        List<Prodotto> listaDuplicati = ProdottiList.generateListaProdottiDuplicati();
        Map<String, List<Prodotto>> mappaProdottiUgualiOrdinati = new TreeMap<>();

        for (Prodotto p : listaDuplicati) {
            // Se la chiave non esiste, crea una nuova ArrayList; poi aggiunge il prodotto alla lista
            mappaProdottiUgualiOrdinati.computeIfAbsent(p.getCodice(), k -> new ArrayList<>()).add(p);
        }

        System.out.printf("%n%nProdotti raggruppati per codice (con duplicati)%n%n");

        for (Map.Entry<String, List<Prodotto>> entry : mappaProdottiUgualiOrdinati.entrySet()) {
            String codice = entry.getKey();
            List<Prodotto> listaProdotti = entry.getValue();

            // Stampa il codice e quanti elementi ci sono associati
            System.out.printf("Codice [%s] - Trovati %d elementi:%n", codice, listaProdotti.size());

            // Stampa ogni prodotto di quella lista
            for (Prodotto p : listaProdotti) {
                System.out.printf("\t-> %s (prezzo: %.2f, desc: %s)%n",
                        p.getClass().getSimpleName(), p.getPrezzo(), p.getDescrizione());
            }
        }
    }
}
