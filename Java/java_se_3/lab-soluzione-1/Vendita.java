public class Vendita {

    private final String data, prodotto, categoria;
    private final int quantita;
    private final double prezzo;

    public Vendita(String data, String prodotto, String categoria, int quantita, double prezzo) {
        this.data = data; this.prodotto = prodotto; this.categoria = categoria;
        this.quantita = quantita; this.prezzo = prezzo;
    }

    public String getData()      { return data; }
    public String getProdotto()  { return prodotto; }
    public String getCategoria() { return categoria; }
    public int    getQuantita()  { return quantita; }
    public double getPrezzo()    { return prezzo; }

    public double totale() { return quantita * prezzo; }

    /** Costruisce una Vendita da una riga CSV separata da punto e virgola. */
    public static Vendita daRigaCsv(String riga) {
        String[] c = riga.split(";");
        if (c.length != 5) throw new IllegalArgumentException("Riga malformata: " + riga);
        return new Vendita(c[0], c[1], c[2], Integer.parseInt(c[3]), Double.parseDouble(c[4]));
    }

    @Override
    public String toString() {
        return String.format("%-20s %-10s %3d x %8.2f = %9.2f", prodotto, categoria, quantita, prezzo, totale());
    }
}
