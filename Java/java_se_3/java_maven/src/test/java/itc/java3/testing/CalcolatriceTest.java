package itc.java3.testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcolatriceTest {

    private final Calcolatrice calcolatrice = new Calcolatrice();

    @Test
    void testSomma() {
        assertEquals(10, calcolatrice.somma(5, 5));
    }

    @Test
    void testSottrazione() {
        assertEquals(5, calcolatrice.sottrazione(10, 5));
    }
}