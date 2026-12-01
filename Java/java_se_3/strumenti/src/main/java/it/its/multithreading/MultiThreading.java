package it.its.multithreading;

import java.util.concurrent.*;

public class MultiThreading {
    public static void main(String[] args) {
        // threads();
        executorTest();
    }

    static void threads() {
        Runnable compito = () -> System.out.println("eseguito da: " + Thread.currentThread().getName());
        new Thread(compito, "thread-1").start(); // parte un thread nuovo
        compito.run();                                 // NON parte niente: chiamata normale

        Thread t = new Thread(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                // Metodo corretto per interrompere il thread
                Thread.currentThread().interrupt();
            }
            System.out.println("il thread ha finito");
        });
        t.start();
        try {
            t.join(); // il main si ferma QUI finché t non finisce
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("il main riparte solo adesso");
    }

    public static void executorTest() {
        ExecutorService pool = Executors.newFixedThreadPool(4); // quattro thread
        Future<Integer> risultato = pool.submit(() -> {
            Thread.sleep(50);
            return 6 * 7;
            });
        System.out.println("submit() restituisce subito, senza aspettare");
        try {
            System.out.println("future.get() aspetta e restituisce: " + risultato.get());
        } catch (InterruptedException e) {
            System.err.println("Interruption caused by: " + e.getCause());
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        pool.shutdown();
        try {
            pool.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("pool chiuso: " + pool.isTerminated());
    }
}


