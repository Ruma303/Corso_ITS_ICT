package it.its.corso;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*  LABORATORIO — eseguitelo cosi' com'e' PRIMA di scrivere qualcosa:
 *  il primo blocco funziona, gli altri no.
 */
public class Crud {
    public static void main(String[] args) throws Exception {

        Database.creaSchema();
        ProdottoDao dao = new ProdottoDao();
        Prodotto p1 = new Prodotto("P007", "Nome", BigDecimal.TEN, 10, 1);


        System.out.println("=== READ: tutti (gia' funziona) ===");
        dao.tutti().forEach(p -> System.out.println("   " + p));

        //  TODO A — cercate P001 e un codice che non esiste, e stampate il risultato.
        //           Suggerimento: .map(Prodotto::getNome).orElse("non trovato")
        System.out.println("=== READ: trovato = " + dao.cercaPerCodice("P001").map(Prodotto::getNome).orElse("Non Trovato"));

        //  TODO B — inserite un prodotto nuovo e stampate l'id che il database gli ha dato.
        Prodotto nuovo = dao.inserisci(p1);
        System.out.println("=== READ: nuovo = " + nuovo.getId());

        //  TODO C — stampate i prodotti sopra i 100 euro.
        dao.sopraPrezzo(BigDecimal.valueOf(100)).forEach(System.out::println);

        //  TODO D — aggiornate il prezzo di un prodotto, e provate anche con un codice
        //           che non esiste: deve restituire false.
        boolean a1 = dao.aggiornaPrezzo("P007", BigDecimal.valueOf(100));
        System.out.println("=== READ: aggiorna prezzo = " + a1 + " P007 -> prezzo: " + dao.cercaPerCodice("P007").get().getPrezzo());
        boolean a2 = dao.aggiornaPrezzo("P99", BigDecimal.valueOf(100));
        System.out.println("=== READ: aggiorna prezzo = " + a2);

        //  TODO E — eliminate il prodotto che avete inserito, e provate a eliminarlo
        //           due volte: la seconda deve restituire false.
        System.out.println("Eliminazione 1: " + dao.elimina("P007"));
        System.out.println("Eliminazione 2: " + dao.elimina("P007"));


        //  TODO F (bonus) — trasferite 5 pezzi da P001 a P003, poi provate a trasferirli
        //           verso un codice inesistente: le giacenze devono restare invariate.
        try {
            Prodotto p01 = dao.cercaPerCodice("P001").get();
            Prodotto p03 = dao.cercaPerCodice("P003").get();

            dao.trasferisci(p01.getCodice(), p03.getCodice(), 5);

            p01 = dao.cercaPerCodice("P001").get();  // ricarica
            p03 = dao.cercaPerCodice("P003").get();  // ricarica

            System.out.println("P01 ha " + p01.getGiacenza() + " giacenze");
            System.out.println("P03 ha " + p03.getGiacenza() + " giacenze");

            dao.trasferisci("P999", "P003", 5);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
