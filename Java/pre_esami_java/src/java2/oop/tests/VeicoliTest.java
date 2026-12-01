package java2.oop.tests;

import java2.comparators.VeicoliPerAnnoImmatricolazione;
import java2.oop.models.Auto;
import java2.oop.models.Furgone;
import java2.oop.models.Veicolo;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class VeicoliTest {

    static private Supplier<List<Veicolo>> veicoli = DataGenerator::getVeicolo;
    // Lista mutabile quando serve
    static private Supplier<List<Veicolo>> veicoliMutabili = () -> new ArrayList<>(veicoli.get());


    public static void main(String[] args) {
        // Test sulle istanze
        oop();

        // Collections
        System.out.println("\nVeicoli ordinati per anno immatricolazione: ");
        List<Veicolo> ordAnno = veicoliOrdinatiAnnoImmatricolazione();
        ordAnno.forEach(System.out::println);

        // Comparators


        // Iterazioni

        // Generics

        // Raggruppamenti

    }

    static void oop() {
        Auto auto = new Auto("AB123CD", 2020, 1600);
        Furgone furgone = new Furgone("EF456GH", 2018, 2500);

        // Composizione
        auto.setMotore("Hybrid");
        furgone.setMotore("Diesel");

        System.out.println(auto);
        System.out.println("Età: " + auto.eta());
        System.out.println("Bollo: " + auto.costoBollo() + " €");
        System.out.println(auto.getMotore());

        System.out.println();

        System.out.println(furgone);
        System.out.println("Età: " + furgone.eta());
        System.out.println("Bollo: " + furgone.costoBollo() + " €");
        System.out.println(furgone.getMotore());
    }


    public static List<Veicolo> veicoliOrdinatiAnnoImmatricolazione() {

        // Istanzio il comparator
        VeicoliPerAnnoImmatricolazione comparator = new VeicoliPerAnnoImmatricolazione();

        // nuova ArrayList ogni volta (non condivisa)
        List<Veicolo> lista = veicoliMutabili.get();

        // Ordino la lista utilizzando il comparator
        lista.sort(comparator);

        // Mostro i veicoli ordinati
        for (Veicolo v : lista) {
            System.out.println(v);
        }

        return lista;
    }


    static LinkedHashSet<Veicolo> veicoliOrdinatiPerTarga() {
        List<Veicolo> lista = veicoliMutabili.get();

        return lista.stream()
                .filter(v -> !v.getTarga().isBlank())
                .sorted() // usa Veicolo.compareTo(), ordina per targa
                // Oppure più esplicito .sorted(Comparator.comparing(Veicolo::getTarga))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }



}