package warehouse.product.collections;

import warehouse.product.models.Prodotto;
import warehouse.product.models.ProdottoDigitale;
import warehouse.product.models.ProdottoFisico;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class ProdottiSet {

    public static Set<Prodotto> generateSetProdotti() {
        List<Prodotto> lista = ProdottiList.generateListaProdotti();
        // I prodotti sono hashati sul codice. Inserire codici già presenti comporta che il set li ignori
        List<Prodotto> duplicati = new LinkedList<>(List.of(
                new ProdottoFisico("1", 15.23, "prodotto 10", 0.02),
                new ProdottoFisico("2", 140.23, "prodotto 9", 16.02),
                new ProdottoFisico("3", 145.23, "prodotto 15", 160.02),
                new ProdottoDigitale("3", 190.0, "prodotto 25", false)
        ));
        lista.addAll(duplicati);
        Set<Prodotto> set = new HashSet<>(lista);

        System.out.printf("%nLista di dimensione: %d %n", lista.size()); // 12
        System.out.printf("%nSet di dimensione: %d %n", set.size());  // 9

        // Utilities
        // Duplicato -> verrà ignorato
        set.add(new ProdottoFisico("1", 15.23, "prodotto 10", 0.02));
        // Hash diverso -> verrà aggiunto al set
        set.add(new ProdottoFisico("45", 51.23, "prodotto 45", 0.02));
        System.out.printf("%nSet di dimensione: %d %n", set.size());  // 10
        return set;
    }

    static void main(String[] args) {
        Set<Prodotto> set = ProdottiSet.generateSetProdotti(); // 10

        // Altri metodi come remove, contains uguali alle liste

        // clear rimuove tutti gli oggetti del set
        set.clear();
        System.out.printf("%nSet di dimensione: %d %n", set.size());  // 0
        System.out.printf("%nSet vuoto? %b %n", set.isEmpty());  // true
    }
}
