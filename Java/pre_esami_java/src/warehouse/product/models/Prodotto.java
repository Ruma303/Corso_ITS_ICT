package warehouse.product.models;

import java.lang.reflect.MalformedParametersException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import warehouse.product.exceptions.InvalidPercException;
import warehouse.product.exceptions.InvalidProduct;
import warehouse.product.exceptions.NegativeValueException;
import warehouse.product.interfaces.CSVHandling;
import warehouse.product.interfaces.GestioneIva;
import warehouse.product.interfaces.Scontabile;

public class Prodotto implements Scontabile, GestioneIva, Comparable<Prodotto>{
    protected static int count = 0;

    private String codice;
    private double prezzo;
    private String descrizione;

    // Per singolo prodotto
    private double percSconto;
    private double percIva;

    // * Metodi statici
    public static int getQuantiProdotti() {
        return Prodotto.count;
    }

    // * Metodi dell'interfaccia Scontabile
    @Override
    public void setSconto(double percentuale) {
        if (percentuale < 0 || percentuale > 100) {
            throw new InvalidPercException(); // O gestita con throws nella firma
        }
        this.percSconto = percentuale / 100.0;
    }

    public double getPercSconto() {
        return percSconto * 100;
    }

    @Override
    public double getPrezzoScontato() {
        // Applica lo sconto specifico del prodotto al prezzo attuale
        return this.prezzo * (1 - this.percSconto);
    }

    // * Metodi dell'interfaccia GestioneIva
    @Override
    public void setIva(double percIva) {
        if (percIva < 0 || percIva > 100) {
            throw new InvalidPercException();
        }
        this.percIva = percIva / 100;
    }

    @Override
    public double getPrezzoIvato() {
        return prezzo * (1 + this.percIva);
    }

    double getPercIva() {
        return this.percIva * 100;
    }


    // * Metodo dell'interfaccia CSVHandling
    public static Prodotto csvLineToObj(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }

        // Usiamo un limitatore -1 per fare in modo che mantenga le colonne vuote finali se presenti
        String[] fields = line.split(",", -1);
        if (fields.length < 5) {
            throw new MalformedParametersException("La riga CSV non ha campi sufficienti");
        }

        String codice = fields[0];
        double prezzo = Double.parseDouble(fields[1]);
        String descrizione = fields[2];
        String strDisponibile = fields[3];
        String strPeso = fields[4];

        // Discriminiamo in base a quale colonna è valorizzata nel CSV
        if (!strDisponibile.isBlank()) {
            // È un prodotto digitale (ha il campo 'disponibile' compilato)
            boolean disponibile = Boolean.parseBoolean(strDisponibile);
            return new ProdottoDigitale(codice, prezzo, descrizione, disponibile);
        }
        else if (!strPeso.isBlank()) {
            // È un prodotto fisico (ha il campo 'pesoKg' compilato)
            double pesoKg = Double.parseDouble(strPeso);
            return new ProdottoFisico(codice, prezzo, descrizione, pesoKg);
        }
        else {
            throw new InvalidProduct("Impossibile determinare il tipo di prodotto: mancano sia disponibilità che peso.");
        }
    }

//    @Override
//    public String objToLine() {
//
//    }


    // * Costruttori
    public Prodotto() {
        this.codice = "N/D";
        this.prezzo = 0.0d;
        this.percSconto = Scontabile.getScontoDefault(); // Default 10%
        this.percIva = GestioneIva.getIvaDefault(); // Default 22%
        Prodotto.count++;
    }

    public Prodotto(String codice, double prezzo) {
        this(); // Chiama il costruttore di default per ereditare il conto e lo sconto base
        this.codice = codice;
        setPrezzo(prezzo);
    }

    public Prodotto(String codice, double prezzo, String descrizione) {
        this(codice, prezzo);
        setDescrizione(descrizione);
    }

    // * Getters e Setters
    public String getCodice() {
        return codice;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public double getPrezzoFinale() {
        // Imponibile (prezzo non Ivato) al quale sottraiamo lo sconto
        double prezzoScontato = getPrezzoScontato();
        // L'iva si calcola sull'importo effettivamente dovuto
        return prezzoScontato * (1 + this.percIva);
    }

    public void setPrezzo(double prezzo) {
        if (prezzo < 0.0) {
            throw new NegativeValueException();
        } else {
            this.prezzo = prezzo;
        }
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        if (descrizione != null && descrizione.length() > 10) {
            this.descrizione = descrizione.substring(0, 10) + "...";
        } else {
            this.descrizione = descrizione;
        }
    }

    // * Utilities
    @Override
    public String toString() {
        String out = String.format(
                "%n - codice: %-10s  ciao" +
                        "%n - costa:  %10.2f € " +
                        "%n - descrizione: %s",
                getCodice(), getPrezzoFinale(), getDescrizione()
        );
        return this.getClass().getSimpleName() + out;
    }

    public void debugPrezzi() {
        System.out.printf("Codice: %-2s | " +
                        "prezzo base: %5.2f | " +
                        "IVA applicata %.2f/100 | " +
                        "sconto applicato %.2f/100 | " +
                        "prezzo finale: %5.2f %n",
                this.getCodice(),
                this.getPrezzo(), // prezzo base senza iva o sconti
                this.getPercIva(),
                this.getPercSconto(),
                this.getPrezzoFinale()
        );
    }

    // * Comparazione tra oggetti
    @Override
    public int hashCode() {
        return Objects.hash(codice);
    }

    @Override
    public boolean equals(Object other) {
        // Vede se l'indirizzo di memoria è lo stesso
        if (this == other) return true;

        // ? this sicuramente non è null dato che stiamo chiamando equals()
        // va verificato solo l'altro oggetto se è null
        if (other == null) {
            return false;
        }

        // Verifica la classe di appartenenza
        if (getClass().equals(other.getClass())) {
            // Ora che la classe di obj sappiamo che è la stessa di this
            // Possiamo fare il casting in sicurezza
            Prodotto obj = (Prodotto) other;

            // Verifica i campi interni
            if (codice.equals(obj.getCodice())) {
                return true;
            }
        }
        return false;
    }

    // * Comparable
    @Override
    public int compareTo(Prodotto o) {
        return this.getCodice().compareTo(o.getCodice());
    }
}
