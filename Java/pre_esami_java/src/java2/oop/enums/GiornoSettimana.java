package java2.oop.enums;

public enum GiornoSettimana {
    LUNEDI("Inizio della settimana"),
    MARTEDI("Secondo giorno"),
    MERCOLEDI("Meta settimana"),
    GIOVEDI("Quasi al weekend"),
    VENERDI("Ultimo giorno lavorativo"),
    SABATO("Weekend!"),
    DOMENICA("Giorno di riposo");

    private final String descrizione;

    GiornoSettimana(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getDescrizione() {
        return descrizione;
    }

    // Factory method di istanza
    public Spedizione creaSpedizione(double costoPersonalizzato) {
        return new Spedizione(this, costoPersonalizzato);
    }

    // Factory method statico
    public static Spedizione creaSpedizioneStatica(GiornoSettimana giorno, double costoPersonalizzato) {
        return new Spedizione(giorno, costoPersonalizzato);
    }
}
