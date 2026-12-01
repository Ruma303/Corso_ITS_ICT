package it.its.corso.dao;

import it.its.corso.entity.Prodotto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/*  LABORATORIO 1 — il CONTRATTO.
 *
 *  Partite dal CRUD che avete scrittoe separatelo in tre pezzi:
 *      entity/Prodotto.java        i dati         (gia' fatto)
 *      dao/ProdottoDao.java        il contratto   (questo file)
 *      dao/JdbcProdottoDao.java    l'implementazione
 *
 *  TODO 1 — dichiarate qui i metodi. REGOLA: nessuna firma deve nominare java.sql,
 *           e nessun metodo deve dichiarare throws SQLException.
 *           Chi usa il DAO non deve sapere che sotto c'e' un database.
 *
 *  Suggerimento sui tipi di ritorno:
 *      inserisci        -> Prodotto (con l'id valorizzato)
 *      cercaPerCodice   -> Optional<Prodotto>
 *      tutti            -> List<Prodotto>
 *      aggiornaPrezzo   -> boolean
 *      elimina          -> boolean
 */
public interface ProdottoDao {

    List<Prodotto> tutti();

    public Optional<Prodotto> cercaPerCodice(String codice);

    public List<Prodotto> sopraPrezzo(BigDecimal soglia);

    public Prodotto inserisci(Prodotto p);

    public boolean aggiornaPrezzo(String codice, BigDecimal nuovoPrezzo);

    public boolean elimina(String codice);

    public void trasferisci(String daCodice, String aCodice, int pezzi);
}
