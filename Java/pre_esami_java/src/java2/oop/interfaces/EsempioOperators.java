package java2.oop.interfaces;


import java2.oop.models.Cliente;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.LongUnaryOperator;
import java.util.function.UnaryOperator;

public class EsempioOperators {

    public static void dimostraUnaryOperator() {
        // UnaryOperator con String: conversione in minuscolo
        UnaryOperator<String> unop = str -> str.toLowerCase();
        System.out.println(unop.apply("Prova Di Stampa Minuscolo"));

        // UnaryOperator con Long: calcolo del quadrato
        UnaryOperator<Long> unop2 = val -> val * val;
        long num = 10;
        System.out.println("Il quadrato di " + num + " e " + unop2.apply(num));

        // Uso di UnaryOperator in-place con List.replaceAll
        List<String> nomi = new ArrayList<>(List.of("paolo", "mario", "antonio"));
        nomi.replaceAll(String::toUpperCase);
        System.out.println("Lista modificata in-place: " + nomi);

        // Composizione di UnaryOperator
        UnaryOperator<String> trim = String::trim;
        UnaryOperator<String> maiuscolo = String::toUpperCase;
        UnaryOperator<String> pulisciEMaiuscolo = str -> trim.andThen(maiuscolo).apply(str);
        System.out.println("Risultato composizione: " + pulisciEMaiuscolo.apply("   java 8   "));
    }

    public static void dimostraBinaryOperator() {
        // BinaryOperator con Double: moltiplicazione
        BinaryOperator<Double> biop = (a1, a2) -> a1 * a2;
        double x = 10.5;
        double y = 15.0;
        System.out.println("La moltiplicazione tra " + x + " ed " + y + " e: " + biop.apply(x, y));

        // BinaryOperator con String: formattazione e concatenazione
        BinaryOperator<String> biop2 = (s1, s2) -> "Ciao " + s1 + " " + s2;

        List<Cliente> utenti = List.of(
                new Cliente("Paolo", "Preite"),
                new Cliente("Mario", "Rossi"),
                new Cliente("Antonio", "Di Girolamo")
        );

        for (Cliente cliente : utenti) {
            System.out.println(biop2.apply(cliente.getNome(), cliente.getCognome()));
        }

        // Uso dei metodi statici minBy e maxBy
        Comparator<String> comparatoreLunghezza = Comparator.comparingInt(String::length);
        BinaryOperator<String> piuLunga = BinaryOperator.maxBy(comparatoreLunghezza);
        System.out.println("Stringa piu lunga: " + piuLunga.apply("Elefante", "Gatto"));

        // Uso di BinaryOperator con Stream.reduce
        List<Integer> numeri = List.of(1, 2, 3, 4, 5);
        BinaryOperator<Integer> somma = Integer::sum;
        int totale = numeri.stream().reduce(0, somma);
        System.out.println("Somma totale via Stream.reduce: " + totale);
    }

    public static void dimostraSpecializzazioniPrimitive() {
        // LongUnaryOperator evita il boxing su valori primitivi long
        LongUnaryOperator quadratoPrimitivo = val -> val * val;
        System.out.println("Quadrato primitivo (LongUnaryOperator): " + quadratoPrimitivo.applyAsLong(12L));

        // DoubleBinaryOperator evita il boxing nelle operazioni aritmetiche
        DoubleBinaryOperator moltiplicazionePrimitiva = (a, b) -> a * b;
        System.out.println("Moltiplicazione primitiva (DoubleBinaryOperator): " + moltiplicazionePrimitiva.applyAsDouble(10.5, 15.0));
    }

    public static void main(String[] args) {
        System.out.println("--- DIMOSTRAZIONE UNARY OPERATOR ---");
        dimostraUnaryOperator();

        System.out.println("\n--- DIMOSTRAZIONE BINARY OPERATOR ---");
        dimostraBinaryOperator();

        System.out.println("\n--- DIMOSTRAZIONE SPECIALIZZAZIONI PRIMITIVE ---");
        dimostraSpecializzazioniPrimitive();
    }
}