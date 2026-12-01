package java1.var_data_1;

public class Main {
    static void main(String[] args) {

        // Dichiarazione variabile
        int a; // Verrà inserito il valore di default (0 per gli interi)
        // ! Non è possibile utilizzare la variabile fino a quando non le assegniamo un valore
        // ! ERRORE ! System.out.println(a);

        // Assegnazione (o riassegnazione)
        a = 10;
        System.out.println("a è stata riassegnata con il valore: " + a);

        // Inizializzazione
        int b = 5;
        final int c = 15; // ! Le costanti vanno possibilmente inizializzate subito con un valore (che non cambia)

        final int d; // * Va bene anche solo dichiararle, ma andranno obbligatoriamente valorizzate in un costruttore
        // System.out.println(d); // ! NON è possibile utilizzare costanti non valorizzate

        // Dati primitivi
        int quantita = 12; // numeri interi
        double prezzo = 9.99; // numeri con la virgola
        boolean disponibile = true;
        char iniziale = 'P'; // un singolo carattere

        // Stringhe
        String codice = "P01"; // testo
        System.out.println(codice + " - " + quantita + " pezzi a " + prezzo);
        System.out.println("Disponibile: " + disponibile + ", iniziale " + iniziale);
        System.out.println(codice.length()); // 3
        System.out.println(codice.toLowerCase()); // p01


        // Casting
        int intero = (int) prezzo; // 9
        System.out.println(intero);
        int somma = 193;
        int quanti = 10;
        double media = (double) somma / quanti; // Casting per preservare i decimali
        System.out.println(media);

        // Stampare con formattazione
        System.out.printf("Prezzo: %.2f euro%n", prezzo);
        System.out.printf("%-10s costa %8.2f euro, %d pezzi%n", "P01", prezzo, 12);

        // Formattazione stringhe
        System.out.println(
                String.format("%-10s costa %8.2f euro, %d pezzi%n", "P01", prezzo, 12)
        );

        // Operatori e casting
        System.out.println(17 / 5);
        System.out.println(17 % 5);
        System.out.println(17.0 / 5);
        System.out.println((double) 17 / 5);
        System.out.println((double) (17 / 5));
        System.out.println((int) 3.99);
        System.out.println("3" + 4 + 5);
        System.out.println(3 + 4 + "5");
    }
}