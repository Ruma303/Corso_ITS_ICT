package java2.optional;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Optional;

public class OptionalTest {

    static void main(String[] args) {
        // * Factory methods di creazione
        try {
            Optional<String> nullOpt = Optional.of(null);
            System.out.println("Valore Presente? " + nullOpt.isPresent());
        } catch (NullPointerException e) {
            System.out.println("Optional.of(null) lancia eccezione NullPointerException");
            System.out.println("caused by: " + e.getCause());
        }

        System.out.println();
        Optional<String> nullSafeOpt = Optional.ofNullable(null);
        System.out.println("Optional.ofNullable non va in errore");
        System.out.println("Optional.ofNullable non va in errore. Valore Presente? " + nullSafeOpt.isPresent());

        System.out.println();
        Optional<String> emptyOpt = Optional.empty();
        System.out.println("Optional.empty() crea un Optional vuoto senza andare in errore");

        // * Controlli
        System.out.println();
        System.out.println("Valore presente? " + emptyOpt.isPresent());
        System.out.println("Valore assente? " + emptyOpt.isEmpty());

        // * Accesso sicuro
        Optional<String> name = Optional.ofNullable("Mario");
        try {
            System.out.println("Nome: " + name.get()); // Lancia eccezione NoSuchElementException se assente
        } catch (NoSuchElementException e) {
            System.out.println("Nessun elemento nella option name");
            System.out.println(e.getMessage());
        }

        // * Gestione valori di default
        // ? Valuta immediatamente il valore di default
        String nomeOrBackup = nullSafeOpt.orElse("Anonimo");
        System.out.println("Nome: " + nomeOrBackup);

        // ? Usa il lazy loading per migliori performance
        String nomeOrSupplier = nullSafeOpt.orElseGet(() -> "Nessun nome nella Option"); // Oppure metodi
        System.out.println("Nome: " + nomeOrSupplier);

        // * Gestione eccezioni
        try {
            String nomeOrException = nullSafeOpt.orElseThrow(RuntimeException::new);
            System.out.println("Nome: " + nomeOrException);
        } catch (RuntimeException e) {
            System.out.println("Eccezione RuntimeException lanciata perché: " + e.getCause());
        }

        // * Azioni condizionali
        Optional<String> nomeOpt = Optional.of("Amedeo");

        nomeOpt.ifPresent(val -> System.out.println("Valore trovato: " + val));

        nomeOpt.ifPresentOrElse(
            val -> System.out.println("Elaborazione del valore: " + val),
            () -> System.out.println("Nessun valore disponibile nel contenitore")
        );
    }
}
