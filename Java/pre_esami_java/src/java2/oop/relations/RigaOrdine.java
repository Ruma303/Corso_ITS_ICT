package java2.oop.relations;

/**
 * Rappresenta una singola riga di un ordine di vendita.
 *
 * Entità associata a OrdineDiVendita tramite una relazione
 * Many-to-One (N:1), navigabile dall'ordine verso le righe.
 */
public class RigaOrdine {

    private long id;
    private String descrizione;
    private int quantita;
    private double prezzoUnitario;

    public RigaOrdine() {
    }

    public RigaOrdine(long id, String descrizione, int quantita, double prezzoUnitario) {
        this.id = id;
        this.descrizione = descrizione;
        this.quantita = quantita;
        this.prezzoUnitario = prezzoUnitario;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public double getPrezzoUnitario() {
        return prezzoUnitario;
    }

    public void setPrezzoUnitario(double prezzoUnitario) {
        this.prezzoUnitario = prezzoUnitario;
    }

    public double calcolaSubtotale() {
        return quantita * prezzoUnitario;
    }

    @Override
    public String toString() {
        return "RigaOrdine{" +
                "id=" + id +
                ", descrizione='" + descrizione + '\'' +
                ", quantita=" + quantita +
                ", prezzoUnitario=" + prezzoUnitario +
                ", subtotale=" + calcolaSubtotale() +
                '}';
    }
}