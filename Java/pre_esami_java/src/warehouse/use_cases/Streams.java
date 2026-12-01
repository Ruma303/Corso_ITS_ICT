package warehouse.use_cases;

import warehouse.product.collections.ProdottiList;
import warehouse.product.models.Prodotto;
import warehouse.product.models.ProdottoDigitale;
import warehouse.product.models.ProdottoFisico;

import java.util.List;

public class Streams {
    static void main(String[] args) {
       List<Prodotto> prodotti = ProdottiList.generateListaProdottiDuplicati();
        System.out.printf("Prodotti duplicati: %d%n", prodotti.size());

       // Use-case usando le stream

        Long numProdottiDistinct = prodotti.stream().distinct().count();
        System.out.printf("Prodotti univoci: %d%n", numProdottiDistinct);

       // Filtrare per tipi di prodotti + Down casting
        List<ProdottoDigitale> prodottiDigitali = prodotti.stream()
                .filter(p -> p instanceof ProdottoDigitale)
                .map(p -> (ProdottoDigitale) p)
                .toList();
        System.out.printf("%nLista prodotti digitali: %d%n%n", prodottiDigitali.size());
        prodottiDigitali.forEach(System.out::println);

        // Alternativa con metodo nativo Class.cast()
        List<ProdottoFisico> prodottiFisici = prodotti.stream()
                .filter(p -> p instanceof ProdottoFisico)
                .map(ProdottoFisico.class::cast) // Fa esattamente lo stesso cast in modo nativo
                .toList();
        System.out.printf("%nLista prodotti fisici: %d%n%n", prodottiFisici.size());
        prodottiFisici.forEach(System.out::println);


    }
}
