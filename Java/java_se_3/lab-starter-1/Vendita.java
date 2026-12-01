import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

/*  LABORATORIO — la riga di vendita
 *  Questa classe e' quasi completa. Manca solo il parsing.
 */
public class Vendita {

    private final String data, prodotto, categoria;
    private final int quantita;
    private final double prezzo;

    public Vendita(String data, String prodotto, String categoria, int quantita, double prezzo) {
        this.data = data;
        this.prodotto = prodotto;
        this.categoria = categoria;
        this.quantita = quantita;
        this.prezzo = prezzo;
    }

    public String getData() {
        return data;
    }

    public String getProdotto() {
        return prodotto;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getQuantita() {
        return quantita;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public double totale() {
        return quantita * prezzo;
    }

    /*  TODO 1 — da una riga CSV a un oggetto.
     *  Le colonne sono separate da ';' e sono cinque:
     *      data;prodotto;categoria;quantita;prezzo
     *  Suggerimenti: riga.split(";")  ·  Integer.parseInt  ·  Double.parseDouble
     *  Se le colonne non sono cinque, lanciate IllegalArgumentException.
     */
    public static Vendita daRigaCsv(String riga) {
        String[] dati = riga.trim().split(";");
        if (dati.length != 5) throw new IllegalArgumentException("Riga non valida");
        return new Vendita(dati[0], dati[1], dati[2], Integer.parseInt(dati[3]), Double.parseDouble(dati[4]));
    }

    @Override
    public String toString() {
        return String.format("%-20s %-10s %3d x %8.2f = %9.2f", prodotto, categoria, quantita, prezzo, totale());
    }
}
