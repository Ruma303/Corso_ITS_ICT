package java2.streams.functions;

import java.util.function.*;

public class TestBasicFunctions {
    public static void main(String[] args) {

        String nome = "Mario";
        String cognome = "Rossi";
        Integer age = 42;

        System.out.println("--- 1. PREDICATE ---");
        // Predicate<T>: accetta un argomento e restituisce boolean. Metodi: test, and, or, negate
        Predicate<Integer> isMaggiorenne = x -> x >= 18;
        Predicate<Integer> isPari = x -> x % 2 == 0;

        // Composizione: maggiorenne E non pari (dispari)
        Predicate<Integer> maggiorenneDispari = isMaggiorenne.and(isPari.negate());
        System.out.println("L'età " + age + " è maggiorenne e dispari? " + maggiorenneDispari.test(age));


        System.out.println("\n--- 2. CONSUMER ---");
        // Consumer<T>: accetta un argomento e non restituisce nulla (void). Metodi: accept, andThen
        Consumer<String> stampaMaiuscolo = s -> System.out.println("MAIUSCOLO: " + s.toUpperCase());
        Consumer<String> stampaLunghezza = s -> System.out.println("Lunghezza caratteri: " + s.length());

        // Composizione: esegue prima la stampa in maiuscolo e poi calcola la lunghezza
        Consumer<String> consumerComposto = stampaMaiuscolo.andThen(stampaLunghezza);
        consumerComposto.accept(nome);


        System.out.println("\n--- 3. SUPPLIER ---");
        // Supplier<T>: non prende argomenti e produce un valore. Metodo: get
        Supplier<String> fornitoreDefault = () -> "Utente Ospite Sconosciuto";
        System.out.println("Valore fornito dal Supplier: " + fornitoreDefault.get());


        System.out.println("\n--- 4. FUNCTION ---");
        // Function<T, R>: prende T e restituisce R. Metodi: apply, andThen, compose
        Function<String, Integer> calcolaLunghezza = s -> s.length();
        Function<Integer, Integer> raddoppia = x -> x * 2;

        // Concatenazione andThen: prima calcola la lunghezza della stringa, poi raddoppia il numero ottenuto
        Function<String, Integer> lunghezzaRaddoppiata = calcolaLunghezza.andThen(raddoppia);
        System.out.println("Lunghezza raddoppiata di 'Mario': " + lunghezzaRaddoppiata.apply(nome));


        System.out.println("\n--- 5. UNARY OPERATOR (Estende Function<T, T>) ---");
        // UnaryOperator<T>: input e output dello stesso tipo. Eredita apply, andThen, compose
        UnaryOperator<String> aggiungiTitolo = s -> "Dott. " + s;
        UnaryOperator<String> toUpper = String::toUpperCase;

        // Composizione con compose: prima applica 'toUpper' su "Mario", poi passa il risultato a 'aggiungiTitolo'
        UnaryOperator<String> titoloMaiuscolo = (UnaryOperator<String>) aggiungiTitolo.compose(toUpper);
        System.out.println("Operatore unario composto: " + titoloMaiuscolo.apply(nome));


        System.out.println("\n--- 6. BI-FUNCTION ---");
        // BiFunction<T, U, R>: prende due argomenti (T, U) e restituisce R. Metodi: apply, andThen
        BiFunction<Number, Number, Double> calcolaMedia = (a, b) -> (a.doubleValue() + b.doubleValue()) / 2.0;
        System.out.println("Media tra 15 e 25: " + calcolaMedia.apply(15, 25));


        System.out.println("\n--- 7. BINARY OPERATOR (Estende BiFunction<T, T, T>) ---");
        // BinaryOperator<T>: due argomenti dello stesso tipo e output dello stesso tipo.
        BinaryOperator<String> unisciStringhe = (n, c) -> n + " " + c;
        String nomeCompleto = unisciStringhe.apply(nome, cognome);
        System.out.println("BinaryOperator (Nome completo): " + nomeCompleto);


        System.out.println("\n--- 8. CATENA MISTA (Function + Predicate logico) ---");
        // Esempio per validare una stringa combinando Function e logica funzionale
        Function<String, String> pulisciStringa = s -> s == null ? "" : s.trim();

        boolean emailValida = pulisciStringa
                .andThen(s -> s.toLowerCase())
                .andThen(s -> s.contains("@") && s.contains("."))
                .apply("   mario.rossi@example.com   ");

        System.out.println("L'email ripulita è valida? " + emailValida);
    }
}