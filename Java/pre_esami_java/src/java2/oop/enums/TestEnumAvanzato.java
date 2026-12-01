package java2.oop.enums;

enum Giorno {
    LUNEDI("Inizio della settimana"),
    MARTEDI("Secondo giorno"),
    MERCOLEDI("Meta settimana"),
    GIOVEDI("Quasi al weekend"),
    VENERDI("Ultimo giorno lavorativo"),
    SABATO("Weekend!"),
    DOMENICA("Giorno di riposo");

    // * Costanti interne
    private final String descrizione;

    // ! Variabili modificabili ! Fortemente sconsigliate, ma consentite
    private double prezzo;

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public double getPrezzo() {
        return prezzo;
    }

    // * Costruttore privato
    Giorno(String descrizione) {
        this.descrizione = descrizione;
    }

    // * Metodi di istanza
    public String getDescrizione() {
        return descrizione;
    }

    public double costoSpedizionePerGiorno() {
        return switch (this) {
            case DOMENICA -> 15.00;
            case SABATO -> 10.00;
            default -> 5.99;
        };
    }

    // * Metodi statici
    public static String calcolaCosto(Giorno giorno) {
        return new StringBuilder()
                .append(String.format("%-10s€", giorno.name()))
                .append(" -> ")
                .append(String.format("%5.2f€",
                        giorno.costoSpedizionePerGiorno()))
                .toString();
    }

    @Override
    public String toString() {
        return "[" + this.name() + "] descrizione: '" + getDescrizione() + "', prezzo: " + getPrezzo()  + "€";
    }
}

public class TestEnumAvanzato {
    static void main(String[] args) {
        Giorno g1 = Giorno.DOMENICA;
        System.out.println(g1.getDescrizione());

        // Iteriamo su tutti i giorni per scoprire i prezzi di spedizione
        for (Giorno g : Giorno.values()) {
            System.out.println("Costo spedizione di " + Giorno.calcolaCosto(g));
        }

        // ! Modifica stato di una enum -> Sconsigliato ma fattibile
        g1.setPrezzo(19.99);
        System.out.println(g1);
        // [DOMENICA] descrizione: 'Giorno di riposo', prezzo: 19.99€

        // ? Reference della stessa istanza enum Giorno.DOMENICA
        Giorno g2 = Giorno.DOMENICA;
        g2.setPrezzo(29.99);
        System.out.println(g1.getPrezzo()); // 29.99
    }
}