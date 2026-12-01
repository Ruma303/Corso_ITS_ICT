package java2.oop.enums;

public class Spedizione {
    private final GiornoSettimana giorno;
    private final double costo;

    public Spedizione(GiornoSettimana giorno, double costo) {
        this.giorno = giorno;
        this.costo = costo;
    }

    public GiornoSettimana getGiorno() {
        return giorno;
    }

    public double getCosto() {
        return costo;
    }

    @Override
    public String toString() {
        return giorno.name() + " -> " + costo + " euro";
    }
}