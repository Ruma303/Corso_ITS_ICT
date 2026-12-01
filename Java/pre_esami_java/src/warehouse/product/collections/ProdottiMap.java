package warehouse.product.collections;

import warehouse.product.models.Prodotto;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ProdottiMap {
    static public Map<String, Prodotto> generateProdottiMap() {
        Map<String, Prodotto> mappa = new HashMap<>(10);
        Set<Prodotto> prodotti = ProdottiSet.generateSetProdotti();
        for (Prodotto p : prodotti) {
            mappa.put(p.getCodice(), p);
        }
        return mappa;
    }

    static void main(String[] args) {
        Map<String, Prodotto> mappa = ProdottiMap.generateProdottiMap();

        // La mappa sarà l'insieme dei due set
        System.out.printf("%nMappa codice -> IProdotto%n");

        System.out.printf("%nUso delle lambda Java 8+%n%n");
        mappa.forEach((codice, prodotto) -> {
            System.out.printf("%-3s -> %s%n", codice, prodotto);
        });

        System.out.printf("%nOppure, iteratori classici%n%n");
        for (Map.Entry<String, Prodotto> entry : mappa.entrySet()) {
            String codice = entry.getKey();
            Prodotto prodotto = entry.getValue();

            System.out.printf("%-3s -> %s%n", codice, prodotto);
        }
    }
}
