package java1.flusso_2;

public class Main {
    static void main(String[] args) {

        // if - else
        double prezzo = 79.90;
        if (prezzo > 50) {
            System.out.println("Spedizione gratuita");
        } else {
            System.out.println("Spedizione: 4,90 euro");
        }

        // if-elseif-else
        prezzo = 150;
        double sconto;
        if (prezzo > 100) {
            sconto = 0.20;
        } else if (prezzo > 50) {
            sconto = 0.10;
        } else {
            sconto = 0.0;
        }
        System.out.printf("Sconto %.2f x100 %n", sconto);

        // Switch case
        String categoria = "ALIMENTARI";
        double iva;
        switch (categoria) {
            case "ELETTRONICA":
                iva = 0.22;
                break;
            case "ALIMENTARI":
                iva = 0.10;
                break;
            default:
                iva = 0.22;
        }
        System.out.println("IVA: " + iva);

        // Switch expression
        iva = switch (categoria) {
            case "ELETTRONICA" -> 0.22;
            case "ALIMENTARI" -> 0.10;
            default -> 0.22;
        };
        System.out.println("IVA: " + iva);

        // Cicli
        for (int i = 0; i <= 5; i++) {
            System.out.println(i);
        }

        int scorte = 3;
        while (scorte > 0) {
            System.out.println("Vendo un pezzo, ne restano " + (scorte - 1));
            scorte--;
        }

        do {
            System.out.println("Almeno una volta");
        } while (scorte > 0);


        /*
        * Esercizio 3.6 — Il magazzino si svuota.
        * Un magazzino contiene 100 pezzi. Ogni giorno se ne vende il 15%
        * delle scorte correnti, arrotondato per difetto (usate un cast a int), ma sempre almeno un pezzo.
        * Con un while, stampate giorno per giorno quanti pezzi restano, perché il magazzino è vuoto.
        * Quanti giorni servono?
        * */

        int pezzi = 100;
        int giorni = 0;
        while (pezzi > 0) {
            // Calcoliamo il 15% arrotondato per difetto (usando il cast a int)
            int venduti = (int) (pezzi * 0.15);

            // Vincolo: "ma sempre almeno un pezzo"
            if (venduti < 1) {
                venduti = 1;
            }

            // Aggiorniamo le scorte e i giorni
            pezzi -= venduti;
            giorni++;

            System.out.printf("Giorno %d: pezzi rimanenti %d%n", giorni, pezzi);
        }

        System.out.printf("Pezzi esauriti in %d giorni", giorni);

    }
}
