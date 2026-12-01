package it.its.multithreading;

import java.util.concurrent.atomic.AtomicInteger;

public class Contatore {
    static int contatore = 0;

    static synchronized void incrementaSincronizzato() {
        contatore++;
    }

    static final AtomicInteger contatoreAtomico = new AtomicInteger();

    public static void main(String[] args) throws InterruptedException {
        Thread[] t = new Thread[10];
        for (int i = 0; i < t.length; i++) {
            t[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    // ! Non sincronizzato: race conditioning
                    //contatore++;

                    // * Soluzione 1
                    incrementaSincronizzato();

                    // * Soluzione 2
                    contatoreAtomico.incrementAndGet();
                }
            });
            t[i].start();
        }
        for (Thread th : t) th.join();
        System.out.println("Contatore = " + contatore + " (attesi 10k)");
        System.out.println("Contatore atomico = " + contatoreAtomico + " (attesi 10k)");
    }
}
