package warehouse.product.interfaces;

import warehouse.product.exceptions.InvalidPercException;

public interface GestioneIva {
    static final double IVA = 0.22d;

    static double getIvaDefault() {
        return IVA; // 22%
    }

    void setIva(double percIva) throws InvalidPercException;

    double getPrezzoIvato();
}
