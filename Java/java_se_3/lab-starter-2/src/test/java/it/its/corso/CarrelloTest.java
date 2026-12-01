package it.its.corso;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

/*  LABORATORIO — scrivete i test del Carrello.
 *  Il primo e' gia' fatto: usatelo come modello.
 *
 *  Struttura Given-When-Then:
 *     given  — prepara la situazione
 *     when   — esegui l'azione da testare
 *     then   — verifica il risultato
 *
 *  La classe Carrello contiene CINQUE bug. Non cercateli leggendo il codice:
 *  scrivete prima il test, e lasciate che li faccia emergere.
 */
class CarrelloTest {

    private Carrello carrello;

    @BeforeEach
    void creaCarrelloVuoto() {            // gira prima di OGNI test
        carrello = new Carrello();
    }

    @Test
    @DisplayName("un carrello appena creato e' vuoto")
    void carrelloNuovoEVuoto() {
        assertEquals(0, carrello.numeroRighe());
        assertEquals(0, carrello.pezziTotali());
        assertEquals(0.0, carrello.imponibile(), 0.001);
    }

    //  TODO 1 — aggiungere due prodotti con codici diversi crea due righe,
    //           e pezziTotali() e' la somma delle quantita'.
    @Test
    @DisplayName("Numero righe = 2 e Pezzi = 8")
    void testCodiciDiversi() {
        carrello.aggiungi(new Prodotto("A", "NomeA", 10.0, 4));
        carrello.aggiungi(new Prodotto("B", "NomeB", 10.0, 4));
        assertEquals(2, carrello.numeroRighe());
        assertEquals(8, carrello.pezziTotali());
    }

    //  TODO 2 — aggiungere DUE VOLTE lo stesso codice deve sommare le quantita',
    //           non sostituire la riga. Una riga sola, e i pezzi sommati.
    //           Suggerimento: assertAll(...) per verificare piu' cose insieme.
    @Test
    @DisplayName("Stesso codice = 1 prodotto")
    void testCodiceIdentico() {
        carrello.aggiungi(new Prodotto("A", "NomeA", 10.0, 4));
        carrello.aggiungi(new Prodotto("A", "NomeB", 10.0, 4));

        assertAll("Una sola riga",
                () -> assertEquals(1, carrello.numeroRighe()),
                () -> assertEquals(8, carrello.pezziTotali()) // Actual = 4
        );
    }

    //  TODO 3 — l'imponibile e' la somma di prezzo x quantita' di tutte le righe.
    @Test
    @DisplayName("Imponibile è somma = (prezzo x quantità) tutti i prodotti")
    void testImponibile() {
        carrello.aggiungi(new Prodotto("A", "NomeA", 29.50, 2));
        carrello.aggiungi(new Prodotto("B", "NomeB", 89.90, 1));

        assertEquals(148.9, carrello.imponibile(), 0.001);
    }

    //  TODO 4 — il caso limite della spedizione: con un imponibile ESATTAMENTE
    //           pari a SOGLIA_SPEDIZIONE_GRATIS (50.00) la spedizione e' gratis.
    //           Provate anche con 49.99: li' si paga.
    @Test
    @DisplayName("Spedizione gratuita a 50.00")
    void testSpedizioneGratuita() {
        carrello.aggiungi(new Prodotto("A", "NomeA", 50.00, 1));
        assertEquals(0.0, carrello.costoSpedizione(), "Spedizione gratuita");
    }

    @Test
    @DisplayName("Spedizione costa 4.90")
    void testSpedizionePagata() {
        carrello.aggiungi(new Prodotto("B", "NomeB", 49.99, 1));
        assertEquals(4.90, carrello.costoSpedizione(), "Spedizione costa 4.90");
    }

    //  TODO 5 — aggiungere un prodotto con quantita' 0 deve essere rifiutato.
    //           Suggerimento: assertThrows(IllegalArgumentException.class, () -> ...)
    @Test
    @DisplayName("Rifiutare quantità 0 lancia ecc")
    void testLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> carrello.aggiungi(new Prodotto()));
    }

    //  TODO 6 — rimuovere un codice che non c'e' deve lanciare NoSuchElementException.
    @Test
    @DisplayName("Rimozione codice non consentita")
    void testRimozioneCodice() {
        carrello.aggiungi(new Prodotto("B", "NomeB", 49.99, 1));
        assertThrows(NoSuchElementException.class, () -> carrello.contenuto().get(0).setCodice(null));
    }

    //  TODO 7 — uno sconto di 1.5 (150%) e uno di -0.1 devono essere rifiutati
    //           con ScontoNonValidoException.
    @Test
    @DisplayName("Sconto 150% rifiutato")
    void testSconto150Rifiutato() {
        carrello.aggiungi(new Prodotto("B", "NomeB", 49.99, 1));
        assertThrows(ScontoNonValidoException.class, () -> carrello.totaleConSconto(1.5));
    }

    @Test
    @DisplayName("Sconto negativo rifiutato")
    void testScontoNegativoRifiutato() {
        carrello.aggiungi(new Prodotto("B", "NomeB", 49.99, 1));
        assertThrows(ScontoNonValidoException.class, () -> carrello.totaleConSconto(-0.1));
    }

    //  TODO 8 — lo sconto si applica all'imponibile, NON alla spedizione:
    //           20.00 scontato del 10% piu' 4.90 di spedizione fa 22.90.
    @Test
    @DisplayName("Sconto applicato all'imponibile. No spedizione")
    void testScontoImponibileNoSpedizione() {
        carrello.aggiungi(new Prodotto("B", "NomeB", 20.00, 1));
        assertEquals(22.90,  carrello.totaleConSconto(0.1), 0.001);
    }
}
