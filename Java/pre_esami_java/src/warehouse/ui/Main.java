package warehouse.ui;

import warehouse.config.CSVConnection;
import warehouse.product.models.Prodotto;
import warehouse.product.models.ProdottoDigitale;
import warehouse.product.models.ProdottoFisico;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
    static void main(String[] args) {

        // * 1. Caricare il CSV trasformandolo in una lista di oggetti

        List<Prodotto> prodotti = CSVConnection.load();
        // ? Debug
//        prodotti.forEach(p -> {
//            System.out.println(p);
//        });

        // * 2. Use-case vari (filtri, stream, ordinamenti, aggiunta di nuovi prodotti)

        System.out.println("Creazione di soli Prodotti fisici:");
        assert prodotti != null;
        List<ProdottoFisico> pf = prodotti.stream()
                .filter(p -> p instanceof ProdottoFisico)
                .map(p -> (ProdottoFisico) p)
                .collect(Collectors.toList());
        pf.forEach(System.out::println);

        System.out.println("Creazione di soli Prodotti digitali:");
        List<ProdottoDigitale> pd = prodotti.stream()
                .filter(p -> p instanceof ProdottoDigitale)
                // Altro esempio di cast
                .map(ProdottoDigitale.class::cast)
                .collect(Collectors.toList());
        pd.forEach(System.out::println);

        // ? Usiamo anche altre collection

        LinkedList<ProdottoDigitale> nonDisponibili = pd.stream()
                .filter(p -> !p.isDisponibile())
                .collect(Collectors.toCollection(LinkedList::new));

        nonDisponibili.addFirst(new ProdottoDigitale("P021", 14.0, "", false));

        System.out.println("Nuovo elemento in testa: " + nonDisponibili.element().toString());
        System.out.println("Ultimo elemento dei prodotti non disponibili: " + nonDisponibili.getLast().toString());

        // ? Iteratori
        System.out.println("\nLista prodotti digitali non disponibili (dall'ultimo):");
        ListIterator<ProdottoDigitale> it = nonDisponibili.listIterator(nonDisponibili.size());
        while (it.hasPrevious()) {
            ProdottoDigitale p = it.previous();
            System.out.println(p);
        }

        // ? Set

        System.out.println("\nCreazione ArrayDeque di mouse");
        ArrayDeque<String> mouseSet = pf.stream()
                .filter(p -> p.getDescrizione().contains("Mouse"))
                .map(Prodotto::getCodice)
                .collect(Collectors.toCollection(ArrayDeque::new));
        mouseSet.forEach(System.out::println);

        // ? Mappe

        System.out.println("\nCreazione mappa con posizione dei mouse in magazzino");
        TreeMap<Integer, String> mouseMap = new TreeMap<>();
        // 2. Iteriamo sul set usando un contatore per tenere traccia della posizione
        int posizione = 0;
        for (String codice : mouseSet) {
            mouseMap.put(posizione, codice);
            posizione++;
        }
        mouseMap.entrySet().forEach(System.out::println);


        // * 3. Salvare la lista aggiornata sul file

        // CSVConnection.save(prodotti);
    }
}
