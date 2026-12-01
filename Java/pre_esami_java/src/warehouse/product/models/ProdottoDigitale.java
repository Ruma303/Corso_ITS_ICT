package warehouse.product.models;

final public class ProdottoDigitale extends Prodotto {
    private boolean disponibile;

    public ProdottoDigitale(String codice, double prezzo, String descrizione, boolean disponibile) {
        super(codice, prezzo, descrizione);
        setDisponibile(disponibile);
    }

    public boolean isDisponibile() {
        return disponibile;
    }

    public void setDisponibile(boolean disponibile) {
        this.disponibile = disponibile;
    }

    @Override
    public String toString() {
        return super.toString() + "\n - disponibile: " + isDisponibile();
    }
}
