package warehouse.product.interfaces;

import warehouse.product.exceptions.InvalidPercException;

public interface Scontabile {
    static double sconto = 0.10D; // Sconto base del 10% ereditato da tutti i prodotti

    static double getScontoDefault() {
        return sconto;
    }

    void setSconto(double percentuale) throws InvalidPercException;

    double getPrezzoScontato();
}
