package java1.array_4;

public class Main {
    static void main(String[] args) {

        double[] prezzi = {9.99, 24.50, 7.20, 12.00};
        int[] dati = new int[5]; // cinque caselle

        dati[0] = 10; // etc.
        System.out.println(prezzi[prezzi.length - 1]); // l'ultimo elemento, qualunque sia la lunghezza

        for (int i = 0; i < prezzi.length; i++) {
            System.out.println("IProdotto " + i + ": " + prezzi[i]);
        }

        for (double p : prezzi) {
            System.out.println(p);
        }

        String[] codici = {"P01", "P02", "P03", "P04"};
        double totale = 0;
        double max = prezzi[0];
        for (int i = 0; i < prezzi.length; i++) {
            System.out.printf("%-5s %10.2f euro%n", codici[i], prezzi[i]);
            totale += prezzi[i];
            if (prezzi[i] > max) {
                max = prezzi[i];
            }
        }
        System.out.printf("%nTotale: %.2f | Media: %.2f | Piu' caro: %.2f%n", totale, totale / prezzi.length, max);
    }
}
