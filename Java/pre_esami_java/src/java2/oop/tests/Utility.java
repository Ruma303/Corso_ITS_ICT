package java2.oop.tests;

import java2.oop.models.Veicolo;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Utility {

    // Singoli elementi
    public static <T> void stampaLista(List<T> lista){
        for (T item : lista) System.out.println(item);
    }

    public static <T> T first(List<T> lista){
        return lista.getFirst();
    }

    public static <T> T get(List<T> lista, int posizione){
        if (lista.isEmpty()) return null;
        if (posizione >= lista.size()) return null;
        return lista.get(posizione);
    }

    public static <T> T random(List<T> lista){
        if (lista.isEmpty()) return null;
        return lista.get((int)(Math.random() * lista.size()));
    }

    public static <T> T last(List<T> lista){
        if (lista.isEmpty()) return null;
        return lista.get(lista.size()-1);
    }

    public static <T extends Number> T min(List<T> lista){
        if (lista.isEmpty()) return null;
        T max = lista.get(0);
        for (T num : lista)
            if (num.doubleValue() > max.doubleValue())
                max = num;
        return max;
    }

    // Bounded Types
    // Qualsiasi elemento, purché sappia confrontarsi
    public static <T extends Comparable<T>> Set<Veicolo> veicoliOrdinatiPerTarga(List<Veicolo> lista){
        Set<Veicolo> set = new TreeSet<>();
        for (Veicolo item : lista) set.add(item);
        return set;
    }
}
