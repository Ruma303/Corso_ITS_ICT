package java1.metodi_5;

public class Main {
    static int massimo(int[] valori) {
        int max = valori[0];
        for (int v : valori) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }

    static double media(int[] valori) {
        int somma = 0;
        for (int v : valori) {
            somma += v;
        }
        return (double) somma / valori.length;
    }

    static void stampaSeparatore(int lunghezza) {
        for (int i = 0; i < lunghezza; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    static boolean contiene(int[] numeri, int valore) {
        boolean trovato = false;
        for (int i = 0; i < numeri.length; i++) {
            if (numeri[i] == valore) {
                trovato = true;
                //? return trovato; // Manca il return
            } else {
                trovato = false;
            }
        }
        return trovato;
    }

    //* Corretto
    static boolean contiene2(int[] numeri, int valore) {
        for (int i = 0; i < numeri.length; i++) {
            if (numeri[i] == valore) {
                return true;
            }
        }
        return false;
    }

    // Overloading

    static int somma(int a, int b) { return a + b; };
    static int somma(int a, int b, int c) { return a + b + c; };
    static double somma(double a, double b) { return a + b; };

    static int somma(int... numbers) {
        int somma = 0;
        for (int n: numbers) {
            somma+= n;
        }
        return somma;
    };

    static void main(String[] args) {
        int[] voti = {18, 23, 30};
        int[] temperature = {12, -3, 7, 15};

        System.out.println("Voto migliore: " + massimo(voti));
        System.out.printf("Media voti: %.2f%n", media(voti));
        System.out.println("Temperatura massima: " + massimo(temperature));

        stampaSeparatore(400);
        System.out.println(contiene(voti, 23)); //! Errato

        // Overloading
        System.out.println(somma(1,3));
        System.out.println(somma(1,3, 4));
        System.out.println(somma(1.3, 2.3));
        System.out.println(somma(1, 2, 1234, 4, 56, 1, 6, 2345, -50000));
    }
}
