package java1.scanner_7;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Inserisci la tua età: ");
        int age = 0;
        try {
                age = sc.nextInt(); // Prendo l'intero
                if (age < 0) {
                    throw new InterruptedException("Si, e se mio nonno avesse 3 palle sarebbe un flipper");
                }
        } catch (InputMismatchException | InterruptedException e) {
            System.err.println("Input errato. Scrivi un numero, coglione");
            System.err.println(e.getMessage());
        } finally {
            sc.nextLine(); // Svuotare il carattere \n dal buffer
        }

        System.out.print("\nInserisci il tuo nome: ");
        String nome = sc.nextLine();

        // L'ideale è prendere sempre una stringa con nextLine e convertire quando possibile
        System.out.print("\nInserisci la tua altezza: ");
       String altezzaInput = sc.nextLine();
       int altezza = 0;
       try {
           altezza = Integer.parseInt(altezzaInput);
       } catch (NumberFormatException no) {
           System.err.println("[" + no.getClass().getSimpleName() + "]: perché l'input "  + no.getCause() +
                   "\n è di tipo: " + altezzaInput.getClass().getSimpleName() + " con messaggio: " + no.getMessage());
       } catch (RuntimeException no) {
           System.err.println(no);
       }

        System.out.printf("Nome:  %s, età: %d, altezza %d %n", nome, age, altezza);

       sc.close();
    }
}
