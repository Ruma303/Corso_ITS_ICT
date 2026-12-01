package java2.collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

enum StatoOrdine {
    NUOVO("In attesa di conferma"),
    CONFERMATO("Ordine confermato"),
    SPEDITO("Ordine spedito"),
    CONSEGNATO("Ordine consegnato"),
    ANNULLATO("Ordine annullato");

    final String descrizione;

    StatoOrdine(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public boolean isFinale() {
        return this == CONSEGNATO || this == ANNULLATO;
    }

    public boolean puoDiventare(StatoOrdine nuovo) {
        return switch (this) {
            case NUOVO -> nuovo == CONFERMATO || nuovo == ANNULLATO;
            case CONFERMATO -> nuovo == SPEDITO || nuovo == ANNULLATO;
            case SPEDITO -> nuovo == CONSEGNATO;
            case CONSEGNATO, ANNULLATO -> false;
            default -> false;
        };
    }
}

class TransizioneNonValidaException extends RuntimeException {

    public TransizioneNonValidaException(StatoOrdine da, StatoOrdine a) {
        super("Transazione da " + da.name() + " a " + a.name() + " non valida");
    }
}

class Ordine {

    private final String codice;
    private final double importo;
    private StatoOrdine stato;

    public Ordine(String codice, double importo) {
        if (importo < 0) throw new IllegalArgumentException("Importo negativo: " + importo);
        this.codice = codice;
        this.importo = importo;
        this.stato = StatoOrdine.NUOVO;
    }

    public String getCodice() {
        return codice;
    }

    public double getImporto() {
        return importo;
    }

    public StatoOrdine getStato() {
        return stato;
    }

    public void cambiaStato(StatoOrdine nuovo) {
        if (nuovo == null) throw new IllegalArgumentException("Stato null non valida");
        if (!stato.puoDiventare(nuovo)) {
            throw new TransizioneNonValidaException(this.stato, nuovo);
        }
        this.stato = nuovo;
    }

    @Override
    public String toString() {
        return String.format("%-6s %8.2f  %-11s", codice, importo, stato);
    }
}


class CodaLavorazione<T> implements Iterable<T> {

    private final Deque<T> elementi = new ArrayDeque<>();

    public void accoda(T elemento) {
        elementi.addLast(elemento);
    }

    public void anticipa(T elemento) {
        elementi.addFirst(elemento);
    }

    public T prossimo() {
        return elementi.pollFirst();
    }

    public T sbircia() {
        return elementi.peekFirst();
    }

    public boolean vuota() {
        return elementi.isEmpty();
    }

    public int quanti() {
        return elementi.size();
    }

    @Override
    public Iterator<T> iterator() {
        return elementi.iterator();
    }
}


public class GestioneOrdini {
    public static void main(String[] args) {

        CodaLavorazione<Ordine> coda = new CodaLavorazione();
        coda.accoda(new Ordine("ORD01", 120.00));
        coda.accoda(new Ordine("ORD02", 45.50));
        coda.accoda(new Ordine("ORD03", 890.00));
        coda.anticipa(new Ordine("URG99", 15.00));

        System.out.println("=== CODA (" + coda.quanti() + " ordini) ===");
        Iterator it1 = coda.iterator();

        while (it1.hasNext() && !coda.vuota()) {
            Ordine o = (Ordine) it1.next();
            System.out.println(o);
        }

        System.out.println("\n=== LAVORAZIONE ===");
        double fatturato = 0.0;

        while (!coda.vuota()) {
            Ordine o = coda.prossimo();
            o.cambiaStato(StatoOrdine.CONFERMATO);
            o.cambiaStato(StatoOrdine.SPEDITO);
            o.cambiaStato(StatoOrdine.CONSEGNATO);
            fatturato += o.getImporto();
            System.out.println(o);
        }
        System.out.println("Somma fatturato di tutti gli importi: " + fatturato);

        System.out.println("\n=== TRANSIZIONI NON AMMESSE ===");
        Ordine o5 = new Ordine("ORD05", 150.00);

        try {
            o5.cambiaStato(StatoOrdine.CONSEGNATO);
        } catch (TransizioneNonValidaException e) {
            System.err.println(e.getMessage());
        }
        System.out.println("Stato attuale ordine 5: " + o5.getStato());
    }
}