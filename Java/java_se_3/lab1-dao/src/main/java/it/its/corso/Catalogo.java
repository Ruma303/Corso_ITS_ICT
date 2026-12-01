package it.its.corso;

import it.its.corso.dao.JdbcProdottoDao;
import it.its.corso.dao.ProdottoDao;
import it.its.corso.eccezioni.AccessoDatiException;
import it.its.corso.entity.Prodotto;

import java.math.BigDecimal;

/*  LABORATORIO 1 — chi usa il DAO.
 *  In questo file NON deve comparire nessun import di java.sql.
 *  Se vi serve, vuol dire che qualcosa e' rimasto dalla parte sbagliata.
 */
public class Catalogo {
    public static void main(String[] args) {

        JdbcProdottoDao jdbc = new JdbcProdottoDao();
        jdbc.creaSchema();

        ProdottoDao dao = jdbc;                 // il tipo e' l'INTERFACCIA

        System.out.println("=== IL CATALOGO ===");
        dao.tutti().forEach(p -> System.out.println("   " + p));
        Prodotto p1 = new Prodotto("P007", "Nome", BigDecimal.TEN, 10, 1);


        //  TODO 4 — inserite un prodotto, cercatelo, aggiornatelo, eliminatelo.
        Prodotto nuovo = dao.inserisci(p1);
        System.out.println("Nuovo prodotto: " + nuovo);

        System.out.println("Cercato P03 " + dao.cercaPerCodice("P03"));

        //  TODO 5 — provate a inserire due volte lo stesso codice e catturate
        //           AccessoDatiException. Stampate il messaggio e getCause().

        try {
            Prodotto nuovo2 = dao.inserisci(p1);
        } catch (AccessoDatiException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Cause: " +  e.getCause());
            e.printStackTrace();
        }
    }
}
