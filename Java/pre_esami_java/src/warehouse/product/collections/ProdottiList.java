package warehouse.product.collections;

import warehouse.product.models.Prodotto;
import warehouse.product.models.ProdottoDigitale;
import warehouse.product.models.ProdottoFisico;

import java.util.*;

public class ProdottiList {
    public static List<Prodotto> generateListaProdotti() {
        List<Prodotto> lista = new ArrayList<>(
                List.of(
                        new ProdottoFisico("1", 40.23, "prodotto 1", 6.),
                        new ProdottoFisico("2", 5.00, "prodotto 2", 15.02),
                        new ProdottoFisico("3", 78.99, "prodotto 3", 9.0),
                        new ProdottoFisico("4", 45.23, "prodotto modificato", 60.02),
                        new ProdottoDigitale("5", 90.0, "prodotto 5", true),
                        new ProdottoDigitale("6", 41.0, "prodotto 6", true),
                        new ProdottoDigitale("7", 27.0, "prodotto 7", false),
                        new ProdottoFisico("8", 103.2, "prodotto fisico 8", 20)
                )
        );
        return lista;
    }

    public static List<Prodotto> generateListaProdottiDuplicati() {
        List<Prodotto> lista = new ArrayList<>(
                List.of(
                        new ProdottoFisico("1", 40.23, "prodotto 1", 6),
                        new ProdottoFisico("1", 41.23, "prodotto 21", 9),
                        new ProdottoFisico("2", 5.00, "prodotto 2", 15.02),
                        new ProdottoFisico("3", 78.99, "prodotto 3", 9.0),
                        new ProdottoFisico("3", 88.99, "prodotto 23", 19.0),
                        new ProdottoFisico("4", 45.23, "prodotto modificato", 60.02),
                        new ProdottoDigitale("5", 90.0, "prodotto 5", true),
                        new ProdottoDigitale("6", 41.0, "prodotto 6", true),
                        new ProdottoDigitale("6", 11.0, "prodotto 26", true),
                        new ProdottoDigitale("7", 27.0, "prodotto 7", true),
                        new ProdottoDigitale("7", 8.3, "prodotto 27", false),
                        new ProdottoFisico("8", 103.2, "prodotto 8", 20)
                )
        );
        return lista;
    }

    public void main() {
        // Testare i metodi di List e ArrayList
        List<Prodotto> lista = ProdottiList.generateListaProdotti();

        for (Prodotto p : lista) {
            System.out.println(p);
        }
        System.out.printf("%nLista di dimensione: %d %n", lista.size());

        // Aggiunta singolo elemento
        Prodotto nuovoProdotto = new ProdottoFisico("10", 15.23, "prodotto 10", 0.02);
        lista.add(nuovoProdotto);
        // Aggiunta in determinata posizione
        lista.add(8, new ProdottoFisico("9", 140.23, "prodotto 9", 16.02));

        List<Prodotto> nuovaLista = new LinkedList<>(List.of(
                new ProdottoFisico("15", 145.23, "prodotto 15", 160.02),
                new ProdottoDigitale("25", 190.0, "prodotto 25", false))
        );

        // Aggiunta di intera collezione
        lista.addAll(nuovaLista);

        // Modifica
        lista.set(10, new ProdottoDigitale("11", 90, "prodotto 11", true));
        System.out.printf("%nLista di dimensione: %d %n", lista.size());

        // Rimozione
        lista.removeLast();

        // Utilities
        System.out.printf("%nLista di dimensione: %d %n", lista.size());
        System.out.println(
                lista.contains(nuovoProdotto)
                        ? "La lista contiene il nuovo prodotto " + nuovoProdotto
                        : "La lista NON contiene il nuovo prodotto " + nuovoProdotto
        );
        System.out.println("Il nuovo prodotto si trova in posizione " + lista.indexOf(nuovoProdotto));
        System.out.println("In posizione 5 abbiamo il prodotto " + lista.get(4));

        // Ulteriore verifica
        /*
        for (IProdotto p : lista) {
            System.out.println(p);
        }*/
    }
}
