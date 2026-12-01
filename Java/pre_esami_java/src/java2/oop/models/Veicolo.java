package java2.oop.models;

import java2.oop.models.composition.Motore;
import java2.oop.models.composition.TipoMotore;

import java.util.Arrays;

public abstract class Veicolo implements Comparable<Veicolo> {

    // Composizione
    Motore motore;

    private final String targa;
    private int annoImmatricolazione;

    public static final int ANNO_CORRENTE = 2026;

    public Veicolo(String targa, int annoImmatricolazione) {
        this.targa = targa;
        this.annoImmatricolazione = annoImmatricolazione;
    }

    public Veicolo(String targa) {
        this(targa, ANNO_CORRENTE);
    }

    public abstract double costoBollo();

    public void setMotore(String tipoMotore) {
        try {
            TipoMotore tipo = TipoMotore.valueOf(tipoMotore);
            this.motore = new Motore(tipo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo Motore non presente. Tipi presenti: "
                    + Arrays.toString(TipoMotore.values()));
        }
    }

    public Motore getMotore() {
        return motore;
    }

    public int eta() {
        return ANNO_CORRENTE - annoImmatricolazione;
    }

    public String getTarga() {
        return targa;
    }

    public int getAnnoImmatricolazione() {
        return annoImmatricolazione;
    }

    public void setAnnoImmatricolazione(int annoImmatricolazione) {
        this.annoImmatricolazione = annoImmatricolazione;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                "{targa='" + targa + '\'' +
                ", annoImmatricolazione=" + annoImmatricolazione +
                '}';
    }

    @Override
    public int compareTo(Veicolo o) {
        return this.getTarga().compareTo(o.getTarga());
    }
}