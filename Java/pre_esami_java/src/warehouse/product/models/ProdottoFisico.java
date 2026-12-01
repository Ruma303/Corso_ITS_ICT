package warehouse.product.models;

final public class ProdottoFisico extends Prodotto {

    private double pesoKg;

    public ProdottoFisico(String codice, double prezzo, String descrizione, double pesoKg) {
        super(codice, prezzo, descrizione);
        setPesoKg(pesoKg);
    }

    public double getPesoKg() {
        return this.pesoKg;
    }

    public void setPesoKg(double peso) {
        if (peso <0.0) {
            throw new IllegalArgumentException("Peso negativo non accettato");
        }
        this.pesoKg = peso;
    }

    @Override
    public String toString() {
        return super.toString() + "\n - peso: " + pesoKg + " Kg";
    }
}