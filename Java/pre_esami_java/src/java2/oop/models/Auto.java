package java2.oop.models;

public class Auto extends Veicolo {

    private int cilindrata;

    public Auto(String targa, int annoImmatricolazione, int cilindrata) {
        super(targa, annoImmatricolazione);
        this.cilindrata = cilindrata;
    }

    public Auto(String targa, int cilindrata) {
        super(targa);
        this.cilindrata = cilindrata;
    }

    @Override
    public double costoBollo() {
        return cilindrata * 0.08;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") +
                ", cilindrata=" + cilindrata +
                '}';
    }
}