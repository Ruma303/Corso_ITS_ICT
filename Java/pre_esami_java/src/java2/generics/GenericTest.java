package java2.generics;

import java2.oop.models.Cliente;
import java2.oop.tests.DataGenerator;
import java2.oop.models.Veicolo;
import java2.oop.tests.Utility;
import java2.oop.tests.VeicoliTest;

import java.util.List;

public class GenericTest {
    static void main(String[] args) {

        Utility u = new Utility();

        List<Veicolo> listaVeicoli = DataGenerator.getVeicolo();
        List<Integer> listaNumeri = DataGenerator.getNumeri();
        List<String> listaNomi = DataGenerator.getNomi();
        List<Cliente> listaClienti  = DataGenerator.getClienti();

        // Polimorfismo attraverso i generics
        System.out.println("\nLista Veicoli: ");
        u.stampaLista(listaVeicoli);
        System.out.println("\nLista Numeri: ");
        u.stampaLista(listaNumeri);
        System.out.println("\nLista Nomi: ");
        u.stampaLista(listaNomi);

        System.out.println("\nTest con un risultato\n");

        System.out.println("\nPrimo elemento di una lista di numeri: ");
        System.out.println(u.first(listaNumeri));
        System.out.println("\nPrimo elemento di una lista di nomi: ");
        System.out.println(u.first(listaNomi));
        System.out.println("\nUltimo elemento di una lista di veicoli: ");
        System.out.println(u.last(listaVeicoli));
        System.out.println("\nNumero randomico tra 0 e 100: ");
        System.out.println(u.random(listaNumeri));

        System.out.println("\nVeicolo casuale: ");
        Veicolo v = u.random(listaVeicoli);
        System.out.println(v);
        if (u.first(listaVeicoli) == v) System.out.printf("%s è il primo veicolo della lista %n", v);
        if (u.last(listaVeicoli) == v) System.out.printf("%s è l'ultimo veicolo della lista %n", v);
        if (u.get(listaVeicoli, 5) == v) System.out.printf("%s è l'ultimo veicolo della lista %n", v);
    }
}
