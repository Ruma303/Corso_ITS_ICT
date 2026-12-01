package java2.optional;

import java.util.Optional;

public class StreamOptional {

    public static String getCittaUtente(Optional<User> userOpt) {
        return userOpt
                // Sia getIndirizzo che getCitta ritornano degli Optional
                // Li estraiamo direttamente con flatMap
                .flatMap(User::getIndirizzo)
                .flatMap(Indirizzo::getCitta)
                .map(String::toUpperCase)
                .orElse("CITTA NON DISPONIBILE");
    }

    public static long lenString() {
        Optional<String> opt = Optional.of("Java");

        opt.stream()
                .map(String::length)
                .forEach(length -> System.out.println("Lunghezza elaborata tramite stream: " + length));

        Optional<String> emptyOpt = Optional.empty();
        long count = emptyOpt.stream().count();
        return count;
    }

    public static void main(String[] args) {
        if (lenString() > 0) System.out.println("Elementi nello stream presenti: " + lenString());
        else System.out.println("Elementi nello stream vuoto");


        User utenteConCitta = new User(new Indirizzo("Milano"));
        String citta = getCittaUtente(Optional.of(utenteConCitta));
        System.out.println("Città elaborata: " + citta);

        User utenteSenzaCitta = new User(null);
        String cittaDefault = getCittaUtente(Optional.of(utenteSenzaCitta));
        System.out.println("Città di fallback: " + cittaDefault);
    }
}


class Indirizzo {
    private String citta;

    public Indirizzo(String citta) {
        this.citta = citta;
    }

    public Optional<String> getCitta() {
        return Optional.ofNullable(citta);
    }
}

class User {
    private Indirizzo indirizzo;

    public User(Indirizzo indirizzo) {
        this.indirizzo = indirizzo;
    }

    public Optional<Indirizzo> getIndirizzo() {
        return Optional.ofNullable(indirizzo);
    }
}
