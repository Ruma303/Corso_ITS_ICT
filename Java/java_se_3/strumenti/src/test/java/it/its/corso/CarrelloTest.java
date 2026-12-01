package it.its.corso;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CarrelloTest {

    private Carrello carrello;

    @BeforeEach
    void setUp() {
        carrello = new Carrello();
    }

    @Test
    @DisplayName("un carrello appena creato e' vuoto")
    void carrelloNuovoEVuoto() {
        assertEquals(0, carrello.numeroRighe());
        // assertEquals(1, carrello.numeroRighe(), "Il carrello è vuoto, non può aspettarsi 1 prodotto");
    }

    @Test
    @DisplayName("aggiungere due prodotti diversi crea due righe")
    void dueProdottiDiversiDueRighe() {
        carrello.aggiungi(new Prodotto("P01", "Mouse", 29.50, 2)); // given / when
        carrello.aggiungi(new Prodotto("P02", "Tastiera", 89.90, 1));
        assertEquals(2, carrello.numeroRighe()); // then
        assertEquals(3, carrello.pezziTotali());
    }

    @Test
    @DisplayName("una quantità non positiva viene rifiutata")
    void quantitaNonPositivaRifiutata() {
        Prodotto zero = new Prodotto("P01", "Mouse", 29.50, 0);
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> carrello.aggiungi(zero));
        assertTrue(e.getMessage().contains("Quantità"));
    }

    @Test
    @DisplayName("aggiungere due volte lo stesso codice somma le quantità")
    void stessoCodiceSommaQuantita() {
        carrello.aggiungi(new Prodotto("P01", "Mouse", 29.50, 2));
        carrello.aggiungi(new Prodotto("P01", "Mouse", 29.50, 3));
        assertAll("una riga sola, cinque pezzi",
                () -> assertEquals(1, carrello.numeroRighe()),
                () -> assertEquals(5, carrello.pezziTotali()),
                () -> assertEquals(147.50, carrello.imponibile(), 0.001));
    }

    @ParameterizedTest
    @ValueSource(doubles = {1.5, -0.1, 2.0})
    void scontiFuoriRangeRifiutati(double percentuale) {
        assertThrows(ScontoNonValidoException.class, () -> carrello.totaleConSconto(percentuale));
    }

    @ParameterizedTest
    @CsvSource({"49.99, 4.90", "50.00, 0.0", "80.00, 0.0"})
    void spedizioneSecondoImponibile(double prezzo, double attesa) {
        carrello.aggiungi(new Prodotto("P01", "Articolo", prezzo, 1));
        assertEquals(attesa, carrello.costoSpedizione(), 0.001);
    }

    @ParameterizedTest(name = "{0} {1}: {2}€ x {3}")
    @CsvFileSource(resources = "/carrello.csv", numLinesToSkip = 1)
    void imponibileESpedizioneDaCSV(String codice, String nome, double prezzo, int quantita,
                                    double imponibileAtteso, double spedizioneAttesa) {
        carrello.aggiungi(new Prodotto(codice, nome, prezzo, quantita));

        assertEquals(imponibileAtteso, carrello.imponibile(), 0.001);
        assertEquals(spedizioneAttesa, carrello.costoSpedizione(), 0.001);
    }

}