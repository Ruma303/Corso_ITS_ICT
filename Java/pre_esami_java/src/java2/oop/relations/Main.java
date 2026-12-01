package java2.oop.relations;

import java.util.Date;

public class Main {

    public static void main(String[] args) {

        // --- 1. ISTANZIAZIONE E COLLEGAMENTO CORRETTO (Associazione Monodirezionale) ---

        // Creazione dell'istanza OrdineDiVendita
        OrdineDiVendita odv = new OrdineDiVendita();
        odv.setId(1001L);
        odv.setDataOrdine(new Date());
        odv.setStatoOrdine(OrdineDiVendita.STATO_SPEDITO);

        // Creazione ed esplicita istanziazione dell'oggetto Cliente
        Cliente cliente = new Cliente();
        cliente.setId(501L);
        cliente.setNome("Francesco");
        cliente.setCognome("De Giusti");
        cliente.setCodiceFiscale("PRTPLA80A01H501Z");

        // Creazione delle righe dell'ordine
        RigaOrdine r1 = new RigaOrdine(1L, "Notebook", 2, 899.99);
        RigaOrdine r2 = new RigaOrdine(2L, "Mouse", 3, 25.50);
        RigaOrdine r3 = new RigaOrdine(3L, "Tastiera", 1, 79.90);

        // Collegamento delle righe all'ordine
        odv.aggiungiRiga(r1);
        odv.aggiungiRiga(r2);
        odv.aggiungiRiga(r3);

        // Navigazione dall'ordine alle righe associate
        for (RigaOrdine riga : odv.getRigheOrdine()) {
            System.out.println(riga);
        }

        // Collegamento dell'associazione: odv possiede il riferimento a cliente
        odv.setCliente(cliente);

        // Accesso navigabile da OrdineDiVendita a Cliente
        System.out.println("Ordine ID: " + odv.getId());
        System.out.println("Cliente associato: " + odv.getCliente().getNome() + " " + odv.getCliente().getCognome());

        // Verifica della non-navigabilita inversa:
        // L'oggetto cliente non dispone di metodi per risalire ad odv (es. cliente.getOrdine() non esiste).


        // --- 2. ISTANZIAZIONE E COLLEGAMENTO CORRETTO (Associazione Bidirezionale) ---

        Utente utente = new Utente(1L, "Mario", "Rossi");
        ContoCorrente conto = new ContoCorrente("IT60X0542811101000000123456");

        // Collegamento dell'associazione (la sincronizzazione gestisce il verso opposto)
        utente.setContoCorrente(conto);

        // Verifica della navigabilita in entrambi i versi
        System.out.println("IBAN del conto dell'utente " + utente.getFirstname() + ": " + utente.getContoCorrente().getIban());
        System.out.println("Titolare del conto " + conto.getIban() + ": " + conto.getUtente().getFirstname());
    }
}
