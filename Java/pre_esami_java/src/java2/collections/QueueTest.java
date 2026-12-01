package java2.collections;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueTest {

    public static void main(String[] args) {
        Queue<String> codaStampa = new LinkedList<>();

        // Inserimento di elementi nella coda tramite offer()
        codaStampa.offer("Documento1.pdf");
        codaStampa.offer("ReportFinanziario.docx");
        codaStampa.offer("Presentazione.pptx");

        System.out.println("Prossimo elemento da elaborare (peek): " + codaStampa.peek());

        // Elaborazione degli elementi in ordine FIFO
        while (!codaStampa.isEmpty()) {
            String documento = codaStampa.poll();
            System.out.println("Elaborazione in corso per: " + documento);
        }

        // Tentativo di prelievo da coda vuota
        String elementoVuoto = codaStampa.poll();
        System.out.println("Risultato del poll su coda vuota: " + elementoVuoto);
    }
}
