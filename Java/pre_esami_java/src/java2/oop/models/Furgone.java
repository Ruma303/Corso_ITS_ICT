package java2.oop.models;

public class Furgone extends Veicolo {

    private int portataKg;

    public Furgone(String targa, int annoImmatricolazione, int portataKg) {
        super(targa, annoImmatricolazione);
        this.portataKg = portataKg;
    }

    public Furgone(String targa, int portataKg) {
        super(targa);
        this.portataKg = portataKg;
    }

    @Override
    public double costoBollo() {
        return portataKg * 0.15 + 100;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") +
                ", portataKg=" + portataKg +
                '}';
    }
}