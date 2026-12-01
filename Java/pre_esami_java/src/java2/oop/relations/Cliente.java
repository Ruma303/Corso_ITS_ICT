package java2.oop.relations;

import java.util.Objects;

/**
 * Rappresenta l'entità Cliente.
 * Classe destinazione nell'associazione monodirezionale con OrdineDiVendita.
 */
public class Cliente {

    private long id;
    private String nome;
    private String cognome;
    private String codiceFiscale;

    public Cliente() {
    }

    public Cliente(long id, String nome, String cognome, String codiceFiscale) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.codiceFiscale = codiceFiscale;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return id == cliente.id || Objects.equals(codiceFiscale, cliente.codiceFiscale);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, codiceFiscale);
    }
}
