package java2.oop.relations;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

/**
 * Rappresenta l'entita OrdineDiVendita.
 * Mantiene un'associazione monodirezionale verso la classe Cliente
 * e una verso la collezione RigaOrdine.
 */
public class OrdineDiVendita {

    private long id;
    private Cliente cliente; // Associazione Monodirezionale 1-a-1 / Many-to-One
    private Date dataOrdine;
    private String statoOrdine;
    private List<RigaOrdine> righeOrdine = new ArrayList<>(); // Associazione Monodirezionale 1-a-Molti

    public static final String STATO_IN_ATTESA = "STATO_IN_ATTESA";
    public static final String STATO_SPEDITO = "STATO_SPEDITO";
    public static final String STATO_CONSEGNATO = "STATO_CONSEGNATO";

    public OrdineDiVendita() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Date getDataOrdine() {
        return dataOrdine;
    }

    public void setDataOrdine(Date dataOrdine) {
        this.dataOrdine = dataOrdine;
    }

    public String getStatoOrdine() {
        return statoOrdine;
    }

    public void setStatoOrdine(String statoOrdine) {
        this.statoOrdine = statoOrdine;
    }

    // Ritorniamo una copia per salvaguardare la lista originale
    public List<RigaOrdine> getRigheOrdine() {
        return List.copyOf(righeOrdine); // Restituisce una copia non modificabile della lista
    }

    public void aggiungiRiga(RigaOrdine riga) {
        if (riga == null) {
            throw new IllegalArgumentException("La riga non può essere null");
        }
        righeOrdine.add(riga);
    }

    public boolean rimuoviRiga(RigaOrdine riga) {
        return righeOrdine.remove(riga);
    }
}